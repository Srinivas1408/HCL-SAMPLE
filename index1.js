const input = document.getElementById("username");
const message = document.getElementById("message");

input.addEventListener("input", function ()
{
    
    /* TODO 1: Get the current value of the input */

    
    const aaa=input.value;
    const onlyletter=/^[a-zA-z]+$/.test(aaa);
    if(aaa.length==0 && onlyletter)
    {
        message.textContent="Enter Username";
        message.style.color="grey";
    }
    if(aaa.length>=6)
    {
        message.textContent="Valid UserName";
        message.style.color="green";
    }
    else
    {
        message.textContent="Invalid Username";
        message.style.color="red";

    }
    /* TODO 2: Check if username length is at least 6 characters */

    /* TODO 3: Display "Valid Username" or "Invalid Username" accordingly */

});
