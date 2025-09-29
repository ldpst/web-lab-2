const overlaySvg = document.getElementById("overlay-svg");

const rSelect = document.getElementById("r-select");
let R = rSelect.value;

function getSvgSize() {
    const rect = overlaySvg.getBoundingClientRect();
    return {width: rect.width, height: rect.height};
}

let vLine = document.createElementNS("http://www.w3.org/2000/svg", "line");
vLine.setAttribute("stroke", "gray");
vLine.setAttribute("stroke-width", "1");
vLine.setAttribute("stroke-dasharray", "4,2");

let hLine = document.createElementNS("http://www.w3.org/2000/svg", "line");
hLine.setAttribute("stroke", "gray");
hLine.setAttribute("stroke-width", "1");
hLine.setAttribute("stroke-dasharray", "4,2");

overlaySvg.appendChild(vLine);
overlaySvg.appendChild(hLine);

overlaySvg.addEventListener("mousemove", (e) => {
    const rect = overlaySvg.getBoundingClientRect();
    const {width, height} = getSvgSize();

    let px = e.clientX - rect.left;
    let py = e.clientY - rect.top;

    vLine.setAttribute("x1", px);
    vLine.setAttribute("y1", 0);
    vLine.setAttribute("x2", px);
    vLine.setAttribute("y2", height);

    hLine.setAttribute("x1", 0);
    hLine.setAttribute("y1", py);
    hLine.setAttribute("x2", width);
    hLine.setAttribute("y2", py);
});

overlaySvg.addEventListener("mouseleave", () => {
    vLine.setAttribute("x1", 0);
    vLine.setAttribute("x2", 0);
    hLine.setAttribute("y1", 0);
    hLine.setAttribute("y2", 0);
});

let pointsGroup = document.createElementNS("http://www.w3.org/2000/svg", "g");
overlaySvg.appendChild(pointsGroup);
let circle = document.createElementNS("http://www.w3.org/2000/svg", "circle");

overlaySvg.addEventListener("click", (e) => {
    R = rSelect.value;

    const rect = overlaySvg.getBoundingClientRect();
    const {width, height} = getSvgSize();

    let px = e.clientX - rect.left;
    let py = e.clientY - rect.top;

    let coords = toGraphCoords(px, py, width, height);

    circle.setAttribute("cx", px);
    circle.setAttribute("cy", py);
    circle.setAttribute("r", 4);
    circle.setAttribute("fill", "red");

    circle.setAttribute("title", `X=${coords.x.toFixed(2)}, Y=${coords.y.toFixed(2)}`);

    pointsGroup.appendChild(circle);

    console.log("Clicked:", coords);
    shoot(coords.x.toFixed(3), coords.y.toFixed(3), R);
});

const overlayError = document.getElementById("overlay-error");

function shoot(x, y, R) {
    if (!checkY(y, overlayError)) {
        return;
    }

    let r = parseFloat(R);
    console.log(x, y, r);
    const form = document.createElement("form");
    form.method = "POST";
    form.action = "/api";

    let data = {"x": x, "y": y, "r": r}
    for (const key in data) {
        if (data.hasOwnProperty(key)) {
            const input = document.createElement("input");
            input.type = "hidden";
            input.name = key;
            input.value = data[key];
            form.appendChild(input);
        }
    }

    document.body.appendChild(form);
    form.submit();


}

function checkY(str, error) {
    if (-5 <= Number(str) && Number(str) <= 3) {
        error.style.display = "none";
        return true;
    } else {
        error.style.display = "block";
        error.textContent = "❌ Недопустимое значение y (от -5 до 3)";
        setTimeout(() => {
            error.style.display = "none";
        },3000)
        return false;
    }
}

function toGraphCoords(px, py, width, height) {
    let scale = width / (2 * R) * 0.8;
    let x = (px - width / 2) / scale;
    let y = -(py - height / 2) / scale;
    return {x, y};
}

function toPixelCoords(x, y, width, height) {
    let scale = width / (2 * R);
    let px = x * scale + width / 2;
    let py = -y * scale + height / 2;
    return {px, py};
}
