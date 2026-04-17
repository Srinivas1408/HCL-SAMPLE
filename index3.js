const input = document.getElementById("in");
const but = document.getElementById("but");
const todolist = document.getElementById("todolist");

but.addEventListener("click", function() {

    if (input.value === "")
        return;

    const li = document.createElement("li");

    const task = document.createElement("span");
    task.textContent = input.value;
    const time = document.createElement("span");
    time.textContent = "00:00";

    const t1 = document.getElementById("t1");
    const t2 = document.getElementById("t2");


    let minutes = parseInt(t1.value) || 0;
    let seconds = parseInt(t2.value) || 0;

    let interval = null;

    function updateTime() 
    {
        time.textContent=String(minutes).padStart(2,"0")+":"+String(seconds).padStart(2,"0");
        

    }
    updateTime();
    const start = document.createElement("button");
    start.textContent = "▶️";

    start.onclick = () => {
        if (interval !== null)
            return; 

        interval = setInterval(() => {
            if (seconds === 0 && minutes === 0) {
                clearInterval(interval);
                interval = null;
                return;
            }
            if (seconds === 0) {
                seconds = 59;
                minutes--;
            } else {
                seconds--;
            }
            updateTime();
        }, 1000);
    };

    const pauseBtn = document.createElement("button");
    pauseBtn.textContent = "⏸️";
    pauseBtn.onclick = () => 
    {

        if(interval!==null)
        {
            clearInterval(interval);
            interval=null;
        }
        
    };

    const resetBtn = document.createElement("button");
    resetBtn.textContent = "🔄";
    resetBtn.onclick = () => {
        clearInterval(interval);
        interval = null;
        minutes = parseInt(t1.value) || 0;
        seconds = parseInt(t2.value) || 0;
        updateTime();
    };

    const deleteli = document.createElement("button");
    deleteli.textContent = "❌";
    deleteli.onclick = () => {
        clearInterval(interval);
        li.remove();
    };

    li.append(task, time, start, pauseBtn, resetBtn, deleteli);
    todolist.append(li);

});