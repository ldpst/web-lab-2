<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <!--    <style>-->
    <!--        @font-face {-->
    <!--            font-family: 'Monofonto';-->
    <!--            src: url('static/font/monofonto.otf') format('opentype');-->
    <!--        }-->

    <!--        body {-->
    <!--            cursor: url('static/cursor/fnv.cur'), auto;-->
    <!--        }-->
    <!--    </style>-->

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>WEB Lab1</title>

    <link rel="stylesheet" href="./css/index.css?v=3">
    <link rel="stylesheet" href="./css/topPanel.css">
</head>
<body>
<script type="module" src="./js/logic.js?v=1"></script>
<script type="module" src="./js/topPanel.js"></script>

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
        <form id="shoot-form" action="api" method="post">
            <div id="table-wrapper">
                <table id="graph-table">
                    <tr>
                        <td>
                            <div class="center-wrapper">
                                <div class="btns">
                                    <div style="padding: 3%">
                                        <span class="select-header" style="padding-right: 3%">Выберите X:</span>
                                        <label>
                                            <select id="x-select" name="x">
                                                <option>-4</option>
                                                <option>-3</option>
                                                <option>-2</option>
                                                <option>-1</option>
                                                <option>0</option>
                                                <option>1</option>
                                                <option>2</option>
                                                <option>3</option>
                                                <option>4</option>
                                            </select>
                                        </label>
                                    </div>
                                </div>
                            </div>
                        </td>
                        <td rowspan="4">
                            <div id="graph-container" data-r="2">
                                <svg id="graph-svg" width="100%" height="100%"></svg>
                                <svg id="overlay-svg" width="100%" height="100%"></svg>
                                <div id="overlay-error" class="error">❌ Введите в формате числа (от -5 до 3)</div>
                            </div>
                        </td>
                    </tr>

                    <tr>
                        <td>
                            <div class="center-wrapper">
                                <div class="btns">
                                    <div class="select-headers">
                                        <span class="select-header">Введите Y:</span>
                                        <span class="select-header">(-5..3)</span>
                                    </div>
                                    <div class="center-wrapper" style="padding: 3%">
                                        <div class="input-wrapper">
                                            <input id="y-input" placeholder="1"
                                                   name="y">
                                            <div id="y-error" class="error">❌ Введите в формате числа (от -5 до 3)</div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <div class="center-wrapper">
                                <div class="btns">
                                    <div style="padding: 3%">
                                        <span class="select-header" style="padding-right: 3%">Выберите R:</span>
                                        <label>
                                            <select id="r-select" name="r">
                                                <option>1</option>
                                                <option>1.5</option>
                                                <option>2</option>
                                                <option>2.5</option>
                                                <option>3</option>
                                            </select>
                                        </label>
                                    </div>
                                </div>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <div class="center-wrapper">
                                <div class="input-wrapper">
                                    <button type="submit" id="send-btn">ОТПРАВИТЬ</button>
                                    <div id="send-error" class="error">❌ Сервер недоступен :c</div>
                                </div>
                                <div>
                                    <button type="button" id="clear-btn">ОЧИСТИТЬ</button>
                                </div>
                            </div>
                        </td>
                    </tr>
                </table>
            </div>
        </form>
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
            </table>
        </div>
    </div>
</div>


<!-- JS Scripts -->

<script type="module" src="./js/graphOverlay.js"></script>

<!-- JS Scripts -->

</body>
</html>