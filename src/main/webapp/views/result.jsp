<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<html>
<head>
    <title>result</title>

    <link rel="stylesheet" href="../css/result.css">
    <link rel="stylesheet" href="../css/topPanel.css">
</head>
<body>
<script type="module" src="../js/topPanel.js"></script>

<div id="screen">
    <div id="mid-panel">
        <div id="top-panel">
            <div id="headers">
                <div>
                    <span style="font-size: 20px">Мельник Фёдор Александрович</span>
                    <br>
                    <span>ISU: 466690</span>
                </div>
                <div>
                    <span>P3206</span>
                    <br>
                    <span>Вариант: 466690</span>
                </div>
            </div>
            <div id="scroll-btn-div">
                <button id="scroll-top-panel-btn">↓</button>
            </div>
        </div>
        <div class="table-scroll-wrapper">
            <table id="res-table">
                <tr>
                    <th colspan="6">
                        <div class="res-header-div">
                            Таблица
                        </div>
                    </th>
                </tr>
                <tr>
                    <td>
                        X
                    </td>
                    <td>
                        Y
                    </td>
                    <td>
                        R
                    </td>
                    <td>
                        Время выполнения
                    </td>
                    <td>
                        Дата
                    </td>
                    <td>
                        Попадание (Y/N)
                    </td>
                </tr>
                <c:forEach var="i" begin="0" end="${applicationScope.shootHandler.results.size() - 1}">
                    <c:set var="shoot" value="${applicationScope.shootHandler.results[applicationScope.shootHandler.results.size() - 1 - i]}"/>
                    <tr>
                        <td>${shoot.x}</td>
                        <td>${shoot.y}</td>
                        <td>${shoot.r}</td>
                        <td>${shoot.duration}</td>
                        <td>${shoot.date}</td>
                        <td>${shoot.check ? "Y" : "N"}</td>
                    </tr>
                </c:forEach>
            </table>
        </div>
        <div class="right-wrapper" style="padding-right: 20px">
            <a href="/">
                <button type="submit" id="gen-button">НАЗАД</button>
            </a>
        </div>
    </div>
</div>
</body>
</html>
