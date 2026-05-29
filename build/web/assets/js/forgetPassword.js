async function forgetPassword() {

    const email = document.getElementById("email").value;

    const emailob = {
        email: email
    };

    const emailJson = JSON.stringify(emailob);

    const response = await fetch(
            "ForgetPassword",{
                method : "POST",
                body:emailJson,
                header : {
                    "Content-Type":"application/json"
                }
            }
            );

if(response.ok){
    const json = await response.json();
    if(json.status){
        window.location = "resetPassword.html";
    }else{
        window.location = "login.html";
    }
    
}else{
    document.getElementById("message").innerHTML = "Forget Password process Failed";
}
}



