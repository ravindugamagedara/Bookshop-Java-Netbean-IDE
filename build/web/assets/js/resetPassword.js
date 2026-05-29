async function resetPassword() {

    const password = document.getElementById("password").value;
    const confirmPassword = document.getElementById("confirmPassword").value;

    const resetpassword = {

        password: password,
        confirmPassword: confirmPassword

    };

    const resetPasswordJson = JSON.stringify(resetpassword);

    const response = await fetch(
            "ResetPassword",
            {
                method: "POST",
                body: resetPasswordJson,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );
    
    if(response.ok){
        const json = await response.json();
        if(json.status){ //if true
            window.location = "login.html";
        }else{
            window.location = "forgotPassword.html";
        }
    }else{
        document.getElementById("message").innerHTML = "Reset Password Process Failed";
    }
    
}


