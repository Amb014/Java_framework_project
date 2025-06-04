package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;

        this.outsourcedPartRepository = outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (partRepository.count() == 0 && productRepository.count() == 0 && outsourcedPartRepository.count() == 0) {

            InhousePart bathbombs = new InhousePart();
            bathbombs.setName("Bathbombs");
            bathbombs.setInv(10);
            bathbombs.setPrice(8.00);
            bathbombs.setId(201);
            bathbombs.setMinAmount(1);
            bathbombs.setMaxAmount(100);
            partRepository.save(bathbombs);

            OutsourcedPart beads = new OutsourcedPart();
            beads.setCompanyName("Amazon");
            beads.setName("Beads");
            beads.setInv(30);
            beads.setPrice(2.00);
            beads.setId(202);
            beads.setMinAmount(1);
            beads.setMaxAmount(100);
            outsourcedPartRepository.save(beads);

            OutsourcedPart dyecolors = new OutsourcedPart();
            dyecolors.setCompanyName("Crayola");
            dyecolors.setName("Dye colors");
            dyecolors.setInv(20);
            dyecolors.setPrice(5.00);
            dyecolors.setId(203);
            dyecolors.setMinAmount(1);
            dyecolors.setMaxAmount(100);
            outsourcedPartRepository.save(dyecolors);

            OutsourcedPart papersheets = new OutsourcedPart();
            papersheets.setCompanyName("PaperMate");
            papersheets.setName("Paper sheets");
            papersheets.setInv(40);
            papersheets.setPrice(2.00);
            papersheets.setId(204);
            papersheets.setMinAmount(1);
            papersheets.setMaxAmount(100);
            outsourcedPartRepository.save(papersheets);

            OutsourcedPart waxflakes = new OutsourcedPart();
            waxflakes.setCompanyName("Walmart");
            waxflakes.setName("Soy Wax Flakes");
            waxflakes.setInv(25);
            waxflakes.setPrice(6.00);
            waxflakes.setId(205);
            waxflakes.setMinAmount(1);
            waxflakes.setMaxAmount(100);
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

            System.out.println("Started in Bootstrap");
            System.out.println("Number of Products" + productRepository.count());
            System.out.println(productRepository.findAll());
            System.out.println("Number of Parts" + partRepository.count());
            System.out.println(partRepository.findAll());


    }
}