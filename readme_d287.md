### C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
**File Name: mainscreen.html**
**Line Numbers: 14, 19, 21, 53**
**change: Updated the title, shop name, product and parts.** 
````
<title>Colorful Creations</title>
````
```
<h1>Customized Gifts</h1>
```
````
<h2>DIY Supplies</h2>
````
````
<h2>Handmade Products</h2>
````

### D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.
**File Name: about.html**
**line numbers: 1 -22**
**changes: Created an about html page** 
````
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>About Us</title>
</head>
<body>

    <h1>Colorful Creations</h1>
    <h2>About Us</h2>
    <p>
        At Colorful Creations we believe that the most meaningful gifts come from the heart.
        Founded by a group of passionate crafters and web developers, our DIY gift-making store is your cozy home for all things handmade.
        Whether you're creating a personalized candle, a heartfelt scrapbook, or a custom ornament, we provide the tools, materials, and inspiration you need to make it magical.
    </p>

<a href="http://localhost:8080/">Return to Main Screen</a>


</body>
</html>
````

**File Name: aboutcontroller.java**
**Line Numbers: 1-19**
**changes: Created a controller and used @GetMapping to map the "about"method to about.html**

````
package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @Autowired
    private ApplicationContext context;

    @GetMapping("/about")
    public String about(Model theModel) {

        return "about";
    }
}
````

### E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.
**File Name: bootstrapdata.java**
**Line Numbers: 44 - 101**
**changes: added 1 inhouse part and 4 outsourced parts. Added and saved 5 new products to the product repository.** 

````
        if (partRepository.count() == 0 && productRepository.count() == 0 && outsourcedPartRepository.count() == 0) {

            InhousePart bathbombs = new InhousePart();
            bathbombs.setName("Bathbombs");
            bathbombs.setInv(10);
            bathbombs.setPrice(8.00);
            bathbombs.setId(201);
            partRepository.save(bathbombs);

            OutsourcedPart beads = new OutsourcedPart();
            beads.setCompanyName("Amazon");
            beads.setName("Beads");
            beads.setInv(30);
            beads.setPrice(2.00);
            beads.setId(202);
            outsourcedPartRepository.save(beads);

            OutsourcedPart dyecolors = new OutsourcedPart();
            dyecolors.setCompanyName("Crayola");
            dyecolors.setName("Dye colors");
            dyecolors.setInv(20);
            dyecolors.setPrice(5.00);
            dyecolors.setId(203);
            outsourcedPartRepository.save(dyecolors);

            OutsourcedPart papersheets = new OutsourcedPart();
            papersheets.setCompanyName("PaperMate");
            papersheets.setName("Paper sheets");
            papersheets.setInv(40);
            papersheets.setPrice(2.00);
            papersheets.setId(204);
            outsourcedPartRepository.save(papersheets);

            OutsourcedPart waxflakes = new OutsourcedPart();
            waxflakes.setCompanyName("Walmart");
            waxflakes.setName("Soy Wax Flakes");
            waxflakes.setInv(25);
            waxflakes.setPrice(6.00);
            waxflakes.setId(205);
            outsourcedPartRepository.save(waxflakes);


            List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                System.out.println(part.getName() + " " + part.getCompanyName());
            }


            Product braceletKit = new Product("Friendship Bracelet Kit", 20.00, 15);
            Product tieDyeShirtKit = new Product("Tie Dye Shirt Kit", 30.00, 15);
            Product candleKit = new Product("Scented Soy Candle Kit", 40.00, 20);
            Product spaKit = new Product("Spa Day Kit", 50.00, 20);
            Product scrapbookKit = new Product("Scrapbook Kit", 60.00, 20);
            productRepository.save(braceletKit);
            productRepository.save(tieDyeShirtKit);
            productRepository.save(candleKit);
            productRepository.save(spaKit);
            productRepository.save(scrapbookKit);

        }
````

### F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
### The “Buy Now” button must be next to the buttons that update and delete products.
**File Name: mainscreen.html**
**Line Numbers: 85**
**Change: added the line of code for the buy now button**
````
<a th:href="@{/buyProduct(productID=${tempProduct.id})}" class="btn btn-primary btn-sm mb-3">Buy Now</a>
````
### The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
**File Name: BuyProductController.java**
**Line Numbers: all**
**Change: Added the buy product method to decrement the inventory by 1 and redirect to the confirmationbuyproduct.html page or failedpurchase.html page**
````
package com.example.demo.controllers;

import com.example.demo.domain.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;


@Controller
public class BuyProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/buyProduct")
    public String buyProduct(@RequestParam("productID") Long theId, Model theModel) {
        Optional<Product> theProduct = productRepository.findById(theId);

        if (theProduct.isPresent()) {
            Product product = theProduct.get();

            if (product.getInv() > 0) {
                product.setInv(product.getInv() - 1);
                productRepository.save(product);

                return "/confirmationbuyproduct";
            } else {
                return "/failedpurchase";
            }

        } else {
            return "/failedpurchase";
        }
    }
}
````
### Display a message that indicates the success or failure of a purchase.
**File Name: confirmationbuyproduct.html**
**File Name: failedpurchase.html**
**Line Numbers: all**
**Change: Created html pages to display the successful purchase message and the failed purchase message .**
````
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Order Confirmation</title>
</head>
<body>

<h1>Your order has been placed successfully!</h1>

<p>
    Thank you for your business!
</p>

<a href="http://localhost:8080/">Return to Main Screen</a>


</body>
</html>
````
````
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Order Confirmation</title>
</head>
<body>

<h1>Your purchase failed</h1>

<p>
    Please try again.
</p>

<a href="http://localhost:8080/">Return to Main Screen</a>


</body>
</html>
````

G.