## Code Change Summary

### C: Customize HTML
- File: `src/main/resources/templates/index.html`
- Line: 14 — Changed `<title>` to “Bellie's Craft Creations”
- Line: 19 — Replaced `<h1>` with branded welcome message
- Line: 20 — Added tagline describing 3D printing, resin works, and crocheting
- Line: 22 — Renamed “Parts” section to “Crafting Materials”
- Line: 54 — Renamed “Products” section to “Finished Creations”

### D: About Page Addition
- File: `src/main/resources/templates/about.html`
- Line: Entire file — Created About page with business description and navigation
- File: `src/main/resources/templates/index.html`
- Line: 21 — Added “About Us” button linking to About page
- File: `MainScreenController.java`
- Line: 55-58 — Added `@GetMapping("/about")` to serve About page

### E. Sample Inventory
- File: `src/main/java/com/example/demo/bootstrap/BootStrapData.java`
- Line: 40–80 — Added logic to insert sample inventory if parts and products are empty
- Change: Added 5 OutsourcedParts and 5 Products relevant to 3D printing, resin works, and crocheting
- Note: Used Set to prevent duplicates; renamed duplicate parts to “Multi-Pack”

### F: "Buy Now" Button Addition
- File: `src/main/resources/templates/mainscreen.html`
- Line: 82-86 — Added POST form with Buy Now button and hidden productID
- Line: 92-97 — Added message display block
- File: `MainScreenControllerr.java`
- Line: 62-80 — Added `@PostMapping("/buyProduct")` to handle purchase logic
- File: `ProductService.java`
- Line: 21 — Added Optional for `buyProduct()` method in controller
- File: `ProductServiceImpl.java`
- Line: 70-73 — Added matching Optional for `buyProduct()` method


### G: Maximum and Minimum Inventory Tracking
- File: `Part.java`
- Line: 111-131 — Added `minInventory` and `maxInventory` fields with validation
- File: `BootStrapData.java`
- Line: 75-76 — Populated min/max inventory values
- File: `InhousePartForm.html` and `OutsourcedPartForm.html`
- Line: 25-29 — Added input fields for min/max inventory 
- File: `AddOutsourcedPartController.java` and `AddInhousePartController.java`
- Line: 45-53 — Enforced inventory bounds between min and max

### H: Validation Between Max and Min Fields
- File: `AddProductController.java` (or equivalent)
- Line: 80-95 — Added validation to prevent associated parts from falling below min inventory
- Line: 107-116 — Created Helper method for a clean controller

### I: Add Unit Tests for Max and Min Fields
- File: `src/test/java/com/example/demo/domain/PartTest.java`
- Line: 161-200 — Added tests for inventory below min, above max, and within bounds

### J: Clean Code for Any Unused Validators
-`DeletePartValidator`
-Line: Whole File - Removed since it was not used anywhere in the project.