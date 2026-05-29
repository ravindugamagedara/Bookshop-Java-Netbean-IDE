async function SignIn() {

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    const signin = {

        email: email,
        password: password
    };

    const signinJson = JSON.stringify(signin);

    const response = await fetch(
            "SignIn",
            {
                method: "POST",
                body: signinJson,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );
    
    if(response.ok){
        const json = await response.json();
        if(json.status){//true
            if(json.message === "1"){
                window.location = "verify-account.html";
            }else{
                window.location = "index.html";
            }
        }else{ //false
            document.getElementById("message").innerHTML = json.message;
        }
    }else{
         document.getElementById("message").innerHTML = "Sign In Failed Please Try Again";
    }

}

