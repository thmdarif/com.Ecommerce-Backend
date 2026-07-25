package com.ecommerce.config;

import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.model.ProductImage;
import com.ecommerce.model.ProductStatus;
import com.ecommerce.model.Role;
import com.ecommerce.model.User;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.RoleRepository;
import com.ecommerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(RoleRepository roleRepository,
                      UserRepository userRepository,
                      CategoryRepository categoryRepository,
                      ProductRepository productRepository,
                      PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // ============================================
        // 1. CREATE ROLES
        // ============================================
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));
        Role customerRole = roleRepository.findByName("ROLE_CUSTOMER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_CUSTOMER")));

        System.out.println("✅ Roles created successfully!");

        // ============================================
        // 2. CREATE ADMIN USER
        // ============================================
        if (!userRepository.findByEmail("admin@example.com").isPresent()) {
            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setPhone("1234567890");
            admin.setEnabled(true);
            admin.setRoles(Set.of(adminRole));
            userRepository.save(admin);
            System.out.println("✅ Admin user created!");
        }

        // ============================================
        // 3. CREATE CUSTOMER USER
        // ============================================
        if (!userRepository.findByEmail("customer@example.com").isPresent()) {
            User customer = new User();
            customer.setFirstName("John");
            customer.setLastName("Doe");
            customer.setEmail("customer@example.com");
            customer.setPassword(passwordEncoder.encode("customer123"));
            customer.setPhone("9876543210");
            customer.setEnabled(true);
            customer.setRoles(Set.of(customerRole));
            userRepository.save(customer);
            System.out.println("✅ Customer user created!");
        }

        // ============================================
        // 4. CREATE CATEGORIES
        // ============================================
        if (categoryRepository.count() == 0) {
            Category men = new Category();
            men.setName("Men");
            men.setDescription("Clothing and accessories for men");
            categoryRepository.save(men);

            Category women = new Category();
            women.setName("Women");
            women.setDescription("Clothing and accessories for women");
            categoryRepository.save(women);

            Category kids = new Category();
            kids.setName("Kids");
            kids.setDescription("Clothing and accessories for kids");
            categoryRepository.save(kids);

            Category footwear = new Category();
            footwear.setName("Footwear");
            footwear.setDescription("Shoes, sneakers, and sandals");
            categoryRepository.save(footwear);

            Category accessories = new Category();
            accessories.setName("Accessories");
            accessories.setDescription("Bags, watches, and jewelry");
            categoryRepository.save(accessories);

            Category electronics = new Category();
            electronics.setName("Electronics");
            electronics.setDescription("Gadgets and electronic devices");
            categoryRepository.save(electronics);

            System.out.println("✅ 6 Categories created!");
        } else {
            System.out.println("ℹ️ Categories already exist. Skipping...");
        }

        // ============================================
        // 5. CREATE 10 SAMPLE PRODUCTS PER CATEGORY
        // ============================================
        if (productRepository.count() == 0) {
            List<Category> allCategories = categoryRepository.findAll();
            String[] brands = {"Nike", "Adidas", "Puma", "Levi's", "Zara", "H&M", "Apple", "Samsung", "Sony", "Bata", "Woodland", "Fossil"};

            for (Category category : allCategories) {
                for (int i = 1; i <= 10; i++) {
                    Product product = new Product();

                    String productName = category.getName() + " Product " + i;
                    product.setName(productName);

                    String catCode = category.getName().substring(0, 3).toUpperCase();
                    String sku = catCode + "-" + String.format("%03d", i);
                    product.setSku(sku);
                    product.setCategory(category);

                    String brand = brands[(int) (Math.random() * brands.length)];
                    product.setBrand(brand);

                    product.setDescription("High quality " + category.getName().toLowerCase() + " product number " + i + ". Perfect for your needs.");

                    double price = 100 + Math.random() * 900;
                    product.setSellingPrice(BigDecimal.valueOf(Math.round(price * 100.0) / 100.0));

                    double discount = Math.random() * 30;
                    product.setDiscountPercentage(BigDecimal.valueOf(Math.round(discount * 100.0) / 100.0));

                    int stock = 10 + (int) (Math.random() * 90);
                    product.setAvailableQuantity(stock);
                    product.setStatus(ProductStatus.ACTIVE);

                    ProductImage image = new ProductImage();
                    image.setProduct(product);
                    image.setImageUrl("https://picsum.photos/seed/" + sku + "/300/300");
                    image.setIsPrimary(true);
                    product.getImages().add(image);

                    productRepository.save(product);
                }
            }
            System.out.println("✅ 60 Sample products created successfully! (10 per category)");
        } else {
            System.out.println("ℹ️ Products already exist. Skipping sample products.");
        }

        System.out.println("🎉 DataLoader completed successfully!");
    }}