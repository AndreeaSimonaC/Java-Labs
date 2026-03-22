<html>
<head>
    <title>Catalog Report</title>
</head>
<body>
<h1>Catalog Items</h1>

<ul>
<#list items as item>
    <li>
        ${item.id} - ${item.title} (${item.location})
    </li>
</#list>
</ul>

</body>
</html>