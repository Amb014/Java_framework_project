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
