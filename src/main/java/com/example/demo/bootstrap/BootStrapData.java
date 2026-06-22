package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
        System.out.println("Started in Bootstrap");

        if (partRepository.count() == 0 && productRepository.count() == 0) {
            Set<String> partNames = new HashSet<>();

            List<OutsourcedPart> sampleParts = List.of(
                    createOutsourcedPart("PLA Filament (White)", 12.99, 50, "MakerSupply Co."),
                    createOutsourcedPart("Resin (Clear UV)", 15.49, 30, "ResinWorks Inc."),
                    createOutsourcedPart("Crochet Hook (Size G)", 3.99, 40, "CraftTools Ltd."),
                    createOutsourcedPart("Yarn (Cotton Blend)", 5.99, 60, "FiberNest"),
                    createOutsourcedPart("Silicone Mold (Coaster)", 7.99, 25, "MoldMagic")
            );

            for (OutsourcedPart part : sampleParts) {
                if (!partNames.add(part.getName())) {
                    part.setName(part.getName() + " Multi-Pack");
                }
                outsourcedPartRepository.save(part);
            }

            List<Product> sampleProducts = List.of(
                    new Product("Custom 3D Printed Keychain", 9.99, 10),
                    new Product("Resin Galaxy Coaster Set", 24.99, 5),
                    new Product("Crocheted Plush Bunny", 19.99, 8),
                    new Product("Personalized Name Tag", 11.99, 12),
                    new Product("Crochet Mug Cozy", 6.99, 15)
            );

            for (Product product : sampleProducts) {
                productRepository.save(product);
            }

            System.out.println("Sample inventory loaded for Bellie's Craft Creations.");
        }

        System.out.println("Number of Products: " + productRepository.count());
        System.out.println("Number of Parts: " + partRepository.count());
    }

    private OutsourcedPart createOutsourcedPart(String name, double price, int inv, String companyName) {
        OutsourcedPart part = new OutsourcedPart();
        part.setName(name);
        part.setPrice(price);
        part.setInv(inv);
        part.setCompanyName(companyName);
        part.setMinInventory(10);
        part.setMaxInventory(100);
        return part;
    }
}