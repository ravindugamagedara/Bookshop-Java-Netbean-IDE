async function lordProductData() {

    const response = await fetch("LordProductData");

    if (response.ok) {
        const json = await response.json(); //servlet eken ena response eka gnnw
        if (json.status) {
            
            //category list eka load krgnnw
            const categorySelect = document.getElementById("categorySelect");
            json.categoryList.forEach(item =>{
               
               const categoryOption = document.createElement("option");
               categoryOption.value = item.id;
               categoryOption.innerHTML = item.name;
               categorySelect.appendChild(categoryOption); 
               
            });
            //category list eka load krgnnw
            const typeSelect = document.getElementById("typeSelect");
            json.typeList.forEach(item =>{
               
               const typeOption = document.createElement("option");
               typeOption.value = item.id;
               typeOption.innerHTML = item.name;
               typeSelect.appendChild(typeOption); 
               
            });
            
            const conditionSelect = document.getElementById("conditionSelect");
            json.qualityList.forEach(item =>{
               
               const conditionOption = document.createElement("option");
               conditionOption.value = item.id;
               conditionOption.innerHTML = item.name;
               conditionSelect.appendChild(conditionOption); 
               
            });
                        
        } else {
            document.getElementById("message").innerHTML = "Unable to Add Product Please Try Again";
        }
    } else {
        document.getElementById("message").innerHTML = "Unable to Add Product Please Try Again";
    }

}

async function addProduct() {
    
    const productName = document.getElementById("productName").value;
    const author = document.getElementById("author").value;
    const categorySelect = document.getElementById("categorySelect").value;
    const price = document.getElementById("price").value;
    const qty = document.getElementById("qty").value;
    const typeSelect = document.getElementById("typeSelect").value;
    const conditionSelect = document.getElementById("conditionSelect").value;
    const img1 = document.getElementById("img1").files[0];
    const description = document.getElementById("description").value;
    
    const form = new FormData();
    form.append("productName",productName);
    form.append("author",author);
    form.append("categorySelect",categorySelect);
    form.append("price",price);
    form.append("qty",qty);
    form.append("typeSelect",typeSelect);
    form.append("conditionSelect",conditionSelect);
    form.append("img1", img1);
    form.append("description",description);
    
    const response = await fetch("SaveProduct",
    {
        method:"POST",
        body: form
    }
    
    );
}

