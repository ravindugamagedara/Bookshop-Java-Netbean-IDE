async function signOut(){
    
 const response = await fetch ("SignOut"); 
    
    if(response.ok){
        const json = await response.json();
        if(json.status){
            window.location = "login.html";
        }else{
            window.location.reload();
        }
    }else{
        
    }
}