package com.itech.itech_backend.modules.core.service;

import com.itech.itech_backend.modules.category.model.Category;
import com.itech.itech_backend.modules.category.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * COMPLETE ITM Category Seeder with all 3 levels
 * Level 0 = Main Category
 * Level 1 = Sub Category
 * Level 2 = Micro Category
 *
 * Seeds 500+ categories from ITM PDF structure
 *
 * NOTE:
 * Flyway SQL migrations now manage category data.
 * This seeder SHOULD NOT AUTO-RUN on startup to avoid duplicates.
 * It will only run when called manually (e.g. from SeederController).
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ITMCategorySeeder {

    private final CategoryRepository categoryRepository;

    /**
     * Optional helper if some code still calls itmCategorySeeder.init().
     * This method does NOT run automatically (no @PostConstruct).
     */
    @Transactional
    public void init() {
        seedAllCategories();
    }

    @Transactional
    public void seedAllCategories() {
        Map<String, Map<String, List<String>>> data = getCategoryData();

        int createdCount = 0;
        int[] mainOrder = {0};

        for (Map.Entry<String, Map<String, List<String>>> mainEntry : data.entrySet()) {
            String mainCatName = mainEntry.getKey();
            Map<String, List<String>> subCats = mainEntry.getValue();
            final int[] mainDisplayOrder = {mainOrder[0]};

            // Create or fetch main category (Level 0)
            Category mainCategory = categoryRepository.findByName(mainCatName)
                    .orElseGet(() -> {
                        Category main = Category.builder()
                                .name(mainCatName)
                                .displayOrder(mainDisplayOrder[0])
                                .isActive(true)
                                .visibleToVendors(true)
                                .visibleToCustomers(true)
                                .categoryLevel(0)
                                .build();
                        return categoryRepository.save(main);
                    });
            mainOrder[0]++;

            // Create sub categories (Level 1)
            int[] subOrder = {0};
            for (Map.Entry<String, List<String>> subEntry : subCats.entrySet()) {
                String subCatName = subEntry.getKey();
                List<String> microCats = subEntry.getValue();
                final int[] subDisplayOrder = {subOrder[0]};

                // Check if sub category exists
                Category subCategory = categoryRepository.findByName(subCatName)
                        .orElseGet(() -> {
                            Category sub = Category.builder()
                                    .name(subCatName)
                                    .parentCategory(mainCategory)
                                    .displayOrder(subDisplayOrder[0])
                                    .isActive(true)
                                    .visibleToVendors(true)
                                    .visibleToCustomers(true)
                                    .categoryLevel(1)
                                    .build();
                            try {
                                return categoryRepository.save(sub);
                            } catch (Exception e) {
                                log.warn("Failed to save sub category: {}", subCatName);
                                return null;
                            }
                        });

                if (subCategory == null) continue;
                subOrder[0]++;

                // Create micro categories (Level 2)
                int microOrder = 0;
                for (String microCatName : microCats) {
                    if (categoryRepository.findByName(microCatName).isEmpty()) {
                        Category micro = Category.builder()
                                .name(microCatName)
                                .parentCategory(subCategory)
                                .displayOrder(microOrder)
                                .isActive(true)
                                .visibleToVendors(true)
                                .visibleToCustomers(true)
                                .categoryLevel(2)
                                .build();
                        try {
                            categoryRepository.save(micro);
                            createdCount++;
                        } catch (Exception e) {
                            log.warn("Failed to save micro category: {}", microCatName);
                        }
                    }
                    microOrder++;
                }
            }
        }

        log.info("✅ ITM Category Seeder: Created {} categories across all 3 levels", createdCount);
    }

    private Map<String, Map<String, List<String>>> getCategoryData() {
        Map<String, Map<String, List<String>>> data = new LinkedHashMap<>();

        // ==================== SECTION 3: ENGINEERING & SERVICES ====================
        Map<String, List<String>> engineeringServices = new LinkedHashMap<>();
        engineeringServices.put("Survey & Soil Investigation", Arrays.asList(
                "Geotechnical Engineering", "Land Survey", "Traffic Survey", "Property Survey",
                "Drone Survey", "LiDAR Survey", "Bathymetric Survey", "GIS Mapping"
        ));
        engineeringServices.put("Engineering Services", Arrays.asList(
                "Industrial & Metal Fabrication", "Metal Finishing & Coating Services",
                "Plant Design & Installation Services", "Electrical & Signaling Contractors",
                "Material Cutting Services", "Manufacturing & Assembling Services",
                "Product Engineering and Prototyping", "Agricultural & Farm Consultants",
                "Waste Management & Control Services", "Dyeing & Printing",
                "Product Packing & Labelling Services", "Door & Window Fabrication Services",
                "Drilling, Boring & Mining Services", "Metal & Plastic Moulding Services",
                "Welding, Soldering & Brazing Service", "Metal Refining and Recycling"
        ));
        data.put("Engineering Services", engineeringServices);

        // ==================== SECTION 4: ARCHITECTURE & INTERIORS ====================
        Map<String, List<String>> architecture = new LinkedHashMap<>();
        architecture.put("Interior Designing & Decoration", Arrays.asList(
                "Modular Kitchen Design", "Interior and Exterior Painting Service", "Interior Designers",
                "Residential Interior Designers", "Home Interior Decorators", "Commercial Interior Designer",
                "Office Interiors", "Full House Interior", "School & College Interior Designers",
                "False Ceiling Designing", "Wall Paneling Services"
        ));
        architecture.put("Building and Flooring Services", Arrays.asList(
                "Tiles Work", "Flooring Services", "Building Repair Services",
                "Swimming Pool Design", "Epoxy Flooring Services", "Sports Flooring Services",
                "Wooden Flooring Services"
        ));
        architecture.put("Doors and Windows", Arrays.asList(
                "Wooden Door", "Metal Doors", "UPVC Windows", "Teak Wood Doors", "Flush Doors",
                "Door", "Aluminium Door", "Window", "Aluminium Window", "Fiber Door",
                "Safety Door", "PVC Doors", "Bathroom Door", "Sliding Doors", "UPVC Doors",
                "Residential Door", "Glass Doors", "Metal Window", "PVC UPVC Fiber Doors",
                "Cabinet Doors", "Fire Doors", "Kitchen Door", "Commercial Door", "Decorative Doors",
                "Industrial Doors", "Garage Doors", "Hardwood Door"
        ));
        architecture.put("Granite, Marble, Sandstone & Others", Arrays.asList(
                "Granite", "Limestone", "Colored Marble", "Marble", "Black Granite",
                "Granite Slab", "Sandstone", "Natural Stone", "Italian Marble", "White Granite",
                "Artificial Stone", "Stone Block", "Countertops", "Indian Marble", "Brown Granite",
                "Red Granite", "Imported Marble", "Kitchen Countertop", "Blue Granite",
                "Slatestone", "Pearl Granite", "Gold Granite"
        ));
        architecture.put("Roofing and False ceiling", Arrays.asList(
                "Roofing Sheets", "Polycarbonate Sheet", "False Ceiling", "Plastic Roofing Sheets",
                "GI Sheets", "Roof Tiles", "Ceiling Panels", "Profile Sheets", "False Ceiling Designing",
                "Metal Roofing Sheet", "Roof Fittings", "Ceiling Accessories", "Skylights",
                "Roofing Material", "Ceiling Cornice", "Roofing Steel Sheet", "Ceiling Board",
                "Roofing Shingles", "Decorative False Ceiling", "Roofing Solutions"
        ));
        architecture.put("Wash Basins, Sanitaryware & Fittings", Arrays.asList(
                "Kitchen Sinks", "Sanitary Ware", "Toilet Seats", "Wash Basins",
                "Toilet Fittings", "Flush Tanks", "Urinals", "Pedestal Wash Basin",
                "Toilet Seat Cover", "Sanitary Fittings", "Plumbing Traps", "Wall Hung Toilets",
                "Waste Couplings", "Bathroom Vanity"
        ));
        architecture.put("Elevators & Escalators", Arrays.asList(
                "Passenger Lifts", "Elevator Part", "Goods Lift", "Hydraulic Lifts",
                "Elevators", "Scissor Lifts", "Elevator Doors", "Elevator Cabin",
                "Bucket Elevator Parts", "Escalators", "Car Lift", "Elevator Servicing",
                "Elevator Sensor"
        ));
        architecture.put("Vitrified Ceramic Floor & Wall Tiles", Arrays.asList(
                "Floor Tiles", "Designer Tiles", "Vitrified Tiles", "Ceramic Tiles",
                "Outdoor Tiles", "Wall Tiles", "Mosaic Tiles", "Bathroom Tiles",
                "Porcelain Tiles", "Insulation/Resistance Tiles", "Kitchen Tiles"
        ));
        architecture.put("Bricks & Construction Aggregates", Arrays.asList(
                "Bricks", "Building Materials", "Block", "Construction Aggregates",
                "Sand", "Concrete Admixture", "Concrete", "Fire Bricks",
                "Refractory Bricks", "Refractory Shapes", "Insulating Brick", "Magnesia Brick"
        ));
        architecture.put("Cement and Concrete", Arrays.asList(
                "Cement", "Plaster", "Cement Grout & Grouting compounds", "Mortar",
                "Cement Plant Machinery & Parts", "Roofing & Special Purpose Cements", "Concrete"
        ));
        architecture.put("Bathroom Accessories", Arrays.asList(
                "Bathroom Accessories", "Soap & Sanitizer Dispenser", "Bathroom Vanity",
                "Bathroom Shelves & Other Accessories", "Bathroom Rack", "Soap Dishes",
                "Bathroom Cabinet", "Toothbrush Holder", "Towel Holder", "Electric Hand Dryer",
                "Paper Dispenser", "Towel Racks", "Robe Hook"
        ));
        data.put("Architecture & Interiors", architecture);

        // ==================== SECTION 5: CONSTRUCTION MATERIALS & MACHINES ====================
        Map<String, List<String>> construction = new LinkedHashMap<>();
        construction.put("Metal Pipe & Plumbing Fittings", Arrays.asList(
                "Pipe Fittings", "Pipe Clamps", "Pipe Nozzles", "Pipe Elbows",
                "Pipe Caps", "Pipe Nipples", "Pipe Tees", "Pipe Unions",
                "Pipe Saddles", "Stainless Steel Pipe Fittings", "Pipe Sleeves",
                "Brass Pipe Fittings", "Pipe Bushings", "Copper Fittings",
                "UPVC Pipe Fittings", "Stainless Steel Tee"
        ));
        construction.put("Paints, Wall Putty & Varnishes", Arrays.asList(
                "Paints", "Waterproof Paint", "Texture Paints", "Surface Polish",
                "Industrial Paints and Coatings", "Spray Paints", "Paint Thinners",
                "Emulsion Paints", "Decorative Paints and coatings", "Exterior Paint",
                "Primer", "PU Paints and Coatings", "Wood & Metal Paint", "Interior Paint",
                "Wall Putty", "Enamel Paints", "Road Marking Paints and Coatings",
                "Varnishes", "Industrial Primer", "Distemper", "Shade Cards",
                "Lacquer", "Marble Granite Polish", "Wax Polish", "Paint Finishes",
                "Paint Applicators", "Powder Coating", "Paint Rollers", "Wood Coatings"
        ));
        construction.put("Cranes, Forklift & Lifting Machines", Arrays.asList(
                "Forklift", "Crane", "Electric Hoists", "Construction Hoist",
                "Crane Spare Parts", "Hydraulic Crane", "Pulleys", "Boom Lift",
                "Light Crane", "Hoist", "Forklift Parts", "Used Crane",
                "Crane Brake", "Belt Pulley", "EOT Cranes", "Crane Control Equipments",
                "Overhead Crane", "Jib Cranes", "Heavy Duty Cranes", "Metal Pulleys",
                "Tower Crane", "Telescopic Cranes", "Wire Rope Pulley", "Gantry Crane",
                "Crane Trolley", "Rope Hoists", "Crane Attachments", "Girder Crane"
        ));
        construction.put("Wood, Plywood, Veneer & Laminates", Arrays.asList(
                "Wall Panels", "Plywoods", "Laminate Sheets", "Wood Boards",
                "Hardwood", "Wood Fuel", "Particle Board", "MDF Board",
                "Wood Log", "Bamboo and bamboo Products", "Wood", "Teak Wood",
                "Wooden Planks", "WPC Board", "Softwood", "Timber",
                "Laminated Panels", "Wall Paneling Services", "Wood Veneer",
                "Wall & Roof Panels", "Door Skin & Laminates"
        ));
        construction.put("Adhesives, Glue and Sealants", Arrays.asList(
                "Tile Adhesives", "Solvent Based Adhesives", "Epoxy Adhesives",
                "Adhesive Gum", "Cyanoacrylate Adhesive", "Structural Adhesives",
                "Acrylic Sealants", "Adhesive Chemical", "Repairing Adhesives",
                "Silicone Sealant", "Polyurethane Sealants", "Bonding Agents",
                "Hot Melt Adhesives", "Resin Adhesives", "Tile and Floor Hardeners",
                "Adhesive Dispensing Equipment", "Body Fillers", "Solvent Cements",
                "Sealants", "Anaerobic Adhesives", "Industrial Adhesives"
        ));
        construction.put("Steel Bars, Rods, Plates & Sheets", Arrays.asList(
                "TMT Bars", "Steel Plates", "SS Sheet", "Steel Bars",
                "Steel Rods", "Mild Steel Bars", "Designer Stainless Steel Sheet",
                "Stainless Steel Bars", "Steel Round Bars", "Stainless Steel Plate",
                "Stainless Steel Round Bar", "Angle Bars"
        ));
        construction.put("Steel Pipes and Tubes", Arrays.asList(
                "MS Pipe", "Stainless Steel Pipes", "Galvanized Pipe", "Square Pipes",
                "Steel Pipes", "Seamless Pipe", "Hollow Sections", "Industrial Steel Pipes",
                "ERW Pipes", "Welded Pipes", "Alloy Steel Pipes", "Saw Pipe"
        ));
        construction.put("PVC, FRP, HDPE & Other Plastic Pipes", Arrays.asList(
                "PVC Pipes", "Agricultural Pipes", "HDPE Pipe", "Plumbing Pipe",
                "Industrial Plastic Pipes", "Drainage Pipe", "Borewell Pipes",
                "Underground Pipe", "UPVC Water Pipes", "CPVC Pipe",
                "Industrial FRP Pipe", "Industrial Nylon Pipe"
        ));
        construction.put("Excavator and Earth Moving Machinery", Arrays.asList(
                "Earthmoving Machinery Parts", "Excavator", "Earthmoving Machinery",
                "Excavator Parts", "Used & Second Hand Backhoe Loader and Excavator",
                "Backhoe Loader", "End Loader", "Bucket & Rock Breaker for Excavator and Backhoe Loader",
                "Earthmoving Bucket", "Wheel Loader", "Motor Grader",
                "Skid Steer Attachments", "Bulldozer", "Road Roller",
                "Earthmoving Equipment Rental"
        ));
        data.put("Construction Materials & Machines", construction);

        // ==================== SECTION 6: AGRICULTURE & FARMING ====================
        Map<String, List<String>> agriculture = new LinkedHashMap<>();
        agriculture.put("Insecticides and Pesticides", Arrays.asList(
                "Insecticides", "Fungicides", "Herbicides", "Acaricide",
                "Termiticide", "Agro Chemicals", "Pesticide Intermediate",
                "Plant Growth Regulators", "Pest Control Chemicals", "Bio Insecticides",
                "Selective Herbicide", "Rodenticides", "Molluscicides"
        ));
        agriculture.put("Farming Tools, Equipment & Machines", Arrays.asList(
                "Agricultural Sprayers", "Agricultural Equipment", "Agricultural Tools",
                "Mini Rice Mill Machine", "Seeding Machine", "Agricultural Machinery",
                "Harvester Machine", "Greenhouse Accessories", "Sprayers Machinery",
                "Threshers", "Agricultural Power Sprayers", "Organic Waste Converter",
                "Food Processing Machinery", "Planter Machine"
        ));
        agriculture.put("Seeds and Plant Saplings", Arrays.asList(
                "Agri Seeds", "Vegetable Seeds", "Seeds", "Grass Seeds",
                "Oil Seeds", "Forest Seeds", "Vegetable & Flower Seeds",
                "Fruit Seeds", "Onion Seeds", "Spice Seeds", "Mustard Seeds"
        ));
        agriculture.put("Fertilizers and Soil Additives", Arrays.asList(
                "Organic Fertilizers and Manure", "Biofertilizers", "Humic Fertilizers",
                "Plant Growth Promoters", "Vermicompost", "Organic Fertilizers",
                "Sulphur", "Soil Conditioner", "Seaweed Extract Fertilizers",
                "Chelated Micronutrients"
        ));
        data.put("Agriculture & Farming", agriculture);

        // ==================== SECTION 7: ELECTRICAL EQUIPMENT ====================
        Map<String, List<String>> electrical = new LinkedHashMap<>();
        electrical.put("Solar & Renewable Energy Products", Arrays.asList(
                "Solar Power Plants", "Solar Panels", "Solar Pumps", "Solar Water Heater",
                "Solar Products", "Solar Plant Mounting Structure", "Solar Home Lights",
                "Solar Charge Controller", "Solar Batteries", "Solar Lights",
                "Windmills & Wind Turbines", "Wind Mills", "Solar System Components",
                "Solar Inverter", "Renewable Energy Accessories"
        ));
        electrical.put("Electric Motors and Components", Arrays.asList(
                "Domestic Appliance Motors", "Electric Motor", "Fan Motor", "Starters",
                "DC Motor", "AC Motor", "Industrial Motors", "Gear Motor",
                "Motor Parts", "Brushless DC Motor", "Gate Motor", "Armature",
                "Induction Motors", "Carbon Brush", "DC Brush Motor", "Servo Motor",
                "Motor Switches", "Electric Actuator", "Stepper Motor", "Motor Housings",
                "Pneumatic Actuators", "Hydraulic Motor", "Synchronous Motor",
                "Air Motors", "Actuators"
        ));
        electrical.put("Switches & Switch Boxes", Arrays.asList(
                "Modular Switches", "Switchboards", "Electrical Switches",
                "Push Button Switches", "Switch Mounting Boxes", "Electromechanical Switches",
                "Industrial Switches", "Rotary Switch", "Limit Switches", "Switch Plate",
                "Timer Switch", "Safety Switches", "Level Switches", "Rocker Switch",
                "Float Switches", "Magnetic Switches", "Control Switch", "Toggle Switches",
                "Flow Switches", "Lighting Switch", "Micro Switches", "Light Dimmer",
                "Proximity Switches"
        ));
        electrical.put("Generators, Turbines & Power Plants", Arrays.asList(
                "Diesel Engine Generator Set", "Generator", "Portable Generator",
                "Residential Generator", "Industrial Engines", "Alternator",
                "Refurbished Generator", "Diesel Engine", "Generator Accessories",
                "Industrial Generator", "Generator Parts", "Renewable Energy Generators",
                "Gas Powered Generators", "Power Plants & Spare Parts",
                "Power Turbine", "Turbine Components", "Alternator Parts"
        ));
        electrical.put("Electrical Cables & Wires", Arrays.asList(
                "Wires", "Electric House Wire", "Armoured Cable", "Aluminum Cables",
                "Industrial Wires", "Submersible Cables", "Power Cable",
                "Insulated Cables", "Multicore Cables", "Signal Cables",
                "AV Cable", "Solar Cable", "Flexible Core Cable",
                "Instrumentation Cable", "Control Cable", "Automotive Cables",
                "Computer Cables", "Electronic Cables", "Thermocouple Cables"
        ));
        data.put("Electrical Equipment", electrical);

        // ==================== SECTION 8: ELECTRONICS & APPLIANCES ====================
        Map<String, List<String>> electronics = new LinkedHashMap<>();
        electronics.put("Computer Hardware & Peripherals", Arrays.asList(
                "Computer Parts", "Motherboard", "Computer Accessories", "USB Gadgets",
                "Laptop Accessories and Parts", "Laptop Body", "LCD Monitor",
                "Computer Keyboard", "Used Computer Parts", "Computer Monitors",
                "Monitor Accessories", "Mouse Pads", "Computer Cabinets",
                "Computer Input Devices", "CPU", "Graphics Card", "Computer Mouse",
                "RAM", "Computer Memory", "LED Monitor", "Laptop Charger",
                "Computer Processor", "Webcam", "Hard Drive Accessories",
                "Optical Drives", "DVD Writer", "Internal Hard Drive", "Computer Speakers"
        ));
        electronics.put("Home Appliances & Kitchen Appliances", Arrays.asList(
                "Washing Machine Spare Parts", "Kitchen Appliance", "Fruit Juicer",
                "Washing Machine for Home", "Home Appliances", "Mixer Grinder",
                "Electric Irons", "Induction Cooker for Home", "Mixer Grinder Spare Parts",
                "Kitchen Chimney for Home", "Blenders", "Electric Kettle",
                "Microwave Oven Parts", "Microwave Oven for Home", "Air Purifier",
                "Dry Iron", "Electric Cooker", "Sandwich Makers", "Dishwasher",
                "Toaster", "Food Processor", "Home Vacuum Cleaner"
        ));
        electronics.put("Indoor Lights & Lighting Accessories", Arrays.asList(
                "LED Lights", "LED Bulb", "Light Bulb", "LED Lighting Materials",
                "LED Driver", "Rechargeable Torches", "Rechargeable Lights",
                "Lighting Component", "Torchlight", "Panel Light", "Ceiling Lights",
                "LED Torch", "Lighting Accessories", "Lamp Holders", "Tube Light",
                "LED Tube Light", "Reading Light", "LED Downlight", "Lighting Fixtures",
                "Light Fittings", "LED Lamp", "Incandescent Lamps",
                "Battery Powered Torches", "CFL Light", "Lamp Parts", "Downlights"
        ));
        electronics.put("Mobile Phone & Accessories", Arrays.asList(
                "Mobile Phones", "Mobile Spare Parts", "Mobile Phone Accessories",
                "Mobile Cover", "Smart Phone", "Mobile Stands", "Power Bank",
                "Mobile Phone Cable", "Mobile Phone Charger", "Mobile Tempered Glass",
                "Mobile Tablet", "SIM Cards", "Corded Telephones", "Walkie Talkie",
                "Designer Mobile Cover", "Mobile Charger Parts", "Feature Phone",
                "Memory Cards", "Cordless Phones", "Telephone Accessories", "Earphones"
        ));
        electronics.put("Domestic Fans, AC & Coolers", Arrays.asList(
                "Air Coolers", "Electric Fans", "Air Conditioner", "Ceiling Fans",
                "Cooler Parts", "Fan Parts", "Table Fan", "Split Air Conditioners",
                "Pedestal Fan", "Exhaust Fans", "Window Air Conditioner",
                "Fan Blades", "Inverter Air Conditioners", "Fan Motor"
        ));
        data.put("Electronics & Appliances", electronics);

        return data;
    }
}
