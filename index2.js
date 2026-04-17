const input = document.getElementById("in");
const but = document.getElementById("but");
const todolist = document.getElementById("todolist");

but.addEventListener("click", function() {

    if (input.value === "")
        return;

    // write code here
    const li=document.createElement("li");
    li.textContent=input.value;
    const remove=document.createElement("button");
    remove.textContent="X";
    remove.style.marginLeft="10px";
    remove.addEventListener("click",function(){
        todolist.removeChild(li);
    });
    li.appendChild(remove);
    todolist.appendChild(li);
    input.value="";

});