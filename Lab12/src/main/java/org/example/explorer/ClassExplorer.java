package org.example.explorer;

import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.net.URL;
import java.net.URLClassLoader;

public class ClassExplorer {

    public static void explore(String folderPath, String packageName) {
        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".class"));
        if (files == null) {
            System.out.println("Folder invalid.");
            return;
        }

        try {
            URL[] urls = {folder.toURI().toURL()};
            URLClassLoader loader = new URLClassLoader(urls);

            for (File file : files) {
                String simpleName = file.getName().replace(".class", "");
                String fullClassName = packageName + "." + simpleName;

                try {

                    Class<?> clazz =
                            loader.loadClass(fullClassName);

                    // verificam daca este annotation
                    if (clazz.isAnnotation()) {

                        System.out.println(
                                "Annotation detected: "
                                        + clazz.getName()
                        );

                        continue;
                    }

                    // doar clase publice
                    if (!Modifier.isPublic(
                            clazz.getModifiers())) {

                        continue;
                    }

                    printClassPrototype(clazz);

                    invokeAnnotatedMethods(clazz);

                } catch (Exception e) {

                    System.out.println(
                            "Cannot load class: "
                                    + fullClassName
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void printClassPrototype(
            Class<?> clazz) {

        System.out.println("\n---");
        System.out.println("CLASS: " + clazz.getName());
        System.out.println("--");

        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            System.out.print(Modifier.toString(method.getModifiers()));
            System.out.print(" ");
            System.out.print(method.getReturnType().getSimpleName());
            System.out.print(" ");
            System.out.print(method.getName());
            System.out.print("(");
            Parameter[] params = method.getParameters();

            for (int i = 0; i < params.length; i++) {
                System.out.print(params[i].getType().getSimpleName());
                if (i < params.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println(")");
        }
    }

    private static void invokeAnnotatedMethods(
            Class<?> clazz) {
        try {
            Object instance =clazz.getDeclaredConstructor().newInstance();
            Method[] methods = clazz.getDeclaredMethods();
            for (Method method : methods) {
                Annotation[] annotations =method.getAnnotations();
                // metoda fara annotation
                if (annotations.length == 0) {
                    continue;
                }
                method.setAccessible(true);
                int paramCount = method.getParameterCount();
                System.out.println("\nInvoking method: " + method.getName());

                // fara parametri
                if (paramCount == 0) {
                    method.invoke(instance);
                }

                // un singur int
                else if (paramCount == 1 &&method.getParameterTypes()[0] == int.class) {
                    method.invoke(instance, 999);
                }
                else {
                    System.out.println("Method skipped " + "(unsupported params)");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}