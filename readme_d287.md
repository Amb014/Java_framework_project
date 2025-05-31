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


