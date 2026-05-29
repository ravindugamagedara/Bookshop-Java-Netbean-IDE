async function SignUp(){
    
    const firstname = document.getElementById("firstname").value;
    const lastname = document.getElementById("lastname").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const confirmpassword = document.getElementById("confirmpassword").value;
    
    //js object ekak hdnw
    
    const user = {
        
        firstname:firstname,
        lastname:lastname,
        email:email,
        password:password,
        confirmpassword:confirmpassword
        
    };
    
    //js obj eka json ekk krnw
    const userJson = JSON.stringify(user);
    
    //fetch eken servlet ekt yauwa
    const response = await fetch(
            "SignUp",
    {
          method:"POST",
          body:userJson,
          header:{
             "Content-Type" : "application/json"
          }   
    }           
    );
    
    if (response.ok){ // ena response eka success nm
        const json = await response.json(); //servlet eken ena response eka json krgnnw
        if(json.status){//true
            window.location = "verify-account.html";
        }else{
            document.getElementById("message").innerHTML = json.message;
        }
    }else{
        document.getElementById("message").innerHTML = "Registration Failed";
    }
    
}

