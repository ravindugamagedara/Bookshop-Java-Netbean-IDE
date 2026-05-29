function lordAllData(){
   lordData();
   lordCityData();
}

async function lordData(){
    
    const response = await fetch("MyProfile");
    if(response.ok){
        const json = await response.json();
        document.getElementById("username").innerHTML = `Welcome, ${json.firstName} ${json.lastName}`;
        document.getElementById("since").innerHTML = `Member since ${json.since}`;
        document.getElementById("firstName").value = json.firstName;
        document.getElementById("lastName").value = json.lastName;
        document.getElementById("email").value = json.email;
        document.getElementById("currentPassword").value = json.password;
        
        if(json.hasOwnProperty("addressList") && json.addressList !== undefined){
            let email;
            let lineOne;
            let lineTwo;
            let city;
            let postalCode;
            let cityId;
            json.addressList.forEach(address => {
               email = address.user.email;
               lineOne = address.lineOne;
               lineTwo = address.lineTwo;
               city = address.city.name;
               postalCode = address.postalCode;
               cityId = address.city.id;
            });
            
            document.getElementById("lineone").value = lineOne;
            document.getElementById("linetwo").value = lineTwo;
            document.getElementById("citySelect").value = Number(cityId);
            document.getElementById("postalCode").value = postalCode;
        }
    }
}

async function lordCityData(){
    const response = await fetch("CityData");
    
    if(response.ok){
        const json = await response.json();
        const citySelect = document.getElementById("citySelect");
        
        json.forEach(city => {
            
             let option = document.createElement("option");
             option.innerHTML = city.name;
             option.value = city.id;
             citySelect.appendChild(option);
        });
       
    }
}

async function saveChanges(){
    
    const firstName = document.getElementById("firstName").value;
    const lastName = document.getElementById("lastName").value;
    const email = document.getElementById("email").value;
    const lineone = document.getElementById("lineone").value;
    const linetwo = document.getElementById("linetwo").value;
    const citySelect = document.getElementById("citySelect").value;
    const postalCode = document.getElementById("postalCode").value;
    const currentPassword = document.getElementById("currentPassword").value;
    const newPassword = document.getElementById("newPassword").value;
    const confirmPassword = document.getElementById("confirmPassword").value;
    
    const userData = {
      
        firstName:firstName,
        lastName:lastName,
        email:email,
        lineone:lineone,
        linetwo:linetwo,
        citySelect:citySelect,
        postalCode:postalCode,
        currentPassword:currentPassword,
        newPassword:newPassword,
        confirmPassword:confirmPassword
        
    };
    
    const userDataJson = JSON.stringify(userData);
    
    
    const response = await fetch("MyProfile",
    {
     method : "PUT",
     body : userDataJson,
     header:{
         "Content Type":"application/json"
     }
    }
    );
    
    if(response.ok){
        const json =await response.json();
        if(json.status){
            lordData();
        }else{
            document.getElementById("message").innerHTML = json.message;
        }
        
    }else{
        document.getElementById("message").innerHTML = "Unable to Update User Profile";
    }
}
