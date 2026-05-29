async function loadProductData(){
    const url = new URLSearchParams(window.location.search);
    if(url.has("id")){
        
        const productId = url.get("id");
        const response = await fetch("LordSingleProduct?id="+productId);
        if(response.ok){
            const json = await response.json();
            if(json.status){
                document.getElementById("img1").src = "product-images\\"+json.product.id+"\\image1.jpg";
                document.getElementById("productTitle").innerHTML = json.product.title;
                document.getElementById("author").innerHTML = "By" +json.product.author.name;
                document.getElementById("publishDate").innerHTML = json.product.added_date;
                document.getElementById("stock").innerHTML = json.product.qty;
                document.getElementById("productPrice").innerHTML = "$"+json.product.price+".00";  
                document.getElementById("description").innerHTML = json.product.description;
                
                const addTocart = document.getElementById("addToCart");
                addTocart.addEventListener(
                        "click" , (e)=>{
                            addtoCart(json.product.id , document.getElementById("addtoCartQty").value);
                    e.preventDefault();
                        });
            }else{
                window.location = "index.html";
            }
        }else{
            
        }
    }
}

function addtoCart(productId , qty){
    
}
