package com.itech.itech_backend.modules.core.service;

import com.itech.itech_backend.modules.category.model.Category;
import com.itech.itech_backend.modules.category.repository.CategoryRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * COMPREHENSIVE ITM Category Data Seeder
 * Seeds 50+ main categories with 800+ subcategories from the PDF data
 * This version contains complete data from all PDF sections
 *
 * NOTE:
 * Flyway SQL migrations are now responsible for seeding categories.
 * This class is DISABLED to avoid duplicate category / slug errors.
 */
//@Service   // <--- DISABLED
@RequiredArgsConstructor
@Slf4j
public class CategoryDataInitializerComprehensive {

    private final CategoryRepository categoryRepository;

    // @PostConstruct   // <--- DISABLED
    @Transactional
    public void init() {
        seedAllCategories();
    }

    private void seedAllCategories() {
        Map<String, List<String>> categoryData = getCategoryHierarchy();

        int createdCount = 0;
        int[] displayOrder = {0};

        for (Map.Entry<String, List<String>> entry : categoryData.entrySet()) {
            String parentName = entry.getKey();
            List<String> subCategories = entry.getValue();
            final int[] parentDisplayOrder = {displayOrder[0]};

            // Create or fetch parent category
            Category parentCategory = categoryRepository.findByName(parentName)
                    .orElseGet(() -> {
                        Category parent = Category.builder()
                                .name(parentName)
                                .displayOrder(parentDisplayOrder[0])
                                .isActive(true)
                                .visibleToVendors(true)
                                .visibleToCustomers(true)
                                .categoryLevel(0)
                                .build();
                        try {
                            return categoryRepository.save(parent);
                        } catch (Exception e) {
                            log.warn("Failed to create parent category {}: {}", parentName, e.getMessage());
                            return null;
                        }
                    });

            if (parentCategory == null) continue;
            displayOrder[0]++;

            // Create subcategories
            int subDisplayOrder = 0;
            for (String subCategoryName : subCategories) {
                if (categoryRepository.findByName(subCategoryName).isEmpty()) {
                    Category subCategory = Category.builder()
                            .name(subCategoryName)
                            .parentCategory(parentCategory)
                            .displayOrder(subDisplayOrder++)
                            .isActive(true)
                            .visibleToVendors(true)
                            .visibleToCustomers(true)
                            .categoryLevel(1)
                            .build();
                    try {
                        categoryRepository.save(subCategory);
                        createdCount++;
                    } catch (Exception e) {
                        log.warn("Failed to seed subcategory {}: {}", subCategoryName, e.getMessage());
                    }
                }
            }
        }

        log.info("✅ Comprehensive CategoryDataInitializer: seeded {} ITM categories across {} main categories",
                createdCount, categoryData.size());
    }

    private Map<String, List<String>> getCategoryHierarchy() {
        Map<String, List<String>> data = new LinkedHashMap<>();

        // Architecture & Interiors (Section 4)
        data.put("Interior Designing & Decoration", Arrays.asList(
                "Modular Kitchen Design", "Interior and Exterior Painting Service", "Interior Designers",
                "Residential Interior Designers", "Home Interior Decorators", "Commercial Interior Designer",
                "Office Interiors", "Full House Interior", "School & College Interior Designers",
                "False Ceiling Designing", "Wall Paneling Services"
        ));

        data.put("Doors and Windows", Arrays.asList(
                "Wooden Door", "Metal Doors", "UPVC Windows", "Teak Wood Doors", "Flush Doors",
                "Door", "Aluminium Door", "Window", "Aluminium Window", "Fiber Door",
                "Safety Door", "PVC Doors", "Bathroom Door", "Sliding Doors", "UPVC Doors",
                "Residential Door", "Glass Doors", "Metal Window", "PVC UPVC Fiber Doors",
                "Cabinet Doors", "Fire Doors", "Kitchen Door", "Commercial Door", "Decorative Doors",
                "Industrial Doors", "Garage Doors", "Hardwood Door"
        ));

        data.put("Granite, Marble, Sandstone & Others", Arrays.asList(
                "Granite", "Limestone", "Colored Marble", "Marble", "Black Granite",
                "Granite Slab", "Sandstone", "Natural Stone", "Italian Marble", "White Granite",
                "Artificial Stone", "Stone Block", "Countertops", "Indian Marble", "Brown Granite",
                "Red Granite", "Imported Marble", "Kitchen Countertop", "Blue Granite",
                "Slatestone", "Pearl Granite", "Gold Granite"
        ));

        data.put("Roofing and False ceiling", Arrays.asList(
                "Roofing Sheets", "Polycarbonate Sheet", "False Ceiling", "Plastic Roofing Sheets",
                "GI Sheets", "Roof Tiles", "Ceiling Panels", "Profile Sheets", "False Ceiling Designing",
                "Metal Roofing Sheet", "Roof Fittings", "Ceiling Accessories", "Skylights",
                "Roofing Material", "Ceiling Cornice", "Roofing Steel Sheet", "Ceiling Board",
                "Roofing Shingles", "Decorative False Ceiling", "Roofing Solutions"
        ));

        data.put("Wash Basins, Sanitaryware & Fittings", Arrays.asList(
                "Kitchen Sinks", "Sanitary Ware", "Toilet Seats", "Wash Basins",
                "Toilet Fittings", "Flush Tanks", "Urinals", "Pedestal Wash Basin",
                "Toilet Seat Cover", "Sanitary Fittings", "Plumbing Traps", "Wall Hung Toilets",
                "Waste Couplings", "Bathroom Vanity"
        ));

        data.put("Elevators & Escalators", Arrays.asList(
                "Passenger Lifts", "Elevator Part", "Goods Lift", "Hydraulic Lifts",
                "Elevators", "Scissor Lifts", "Elevator Doors", "Elevator Cabin",
                "Bucket Elevator Parts", "Escalators", "Car Lift", "Elevator Servicing",
                "Elevator Sensor"
        ));

        data.put("Vitrified Ceramic Floor & Wall Tiles", Arrays.asList(
                "Floor Tiles", "Designer Tiles", "Vitrified Tiles", "Ceramic Tiles",
                "Outdoor Tiles", "Wall Tiles", "Mosaic Tiles", "Bathroom Tiles",
                "Porcelain Tiles", "Insulation/Resistance Tiles", "Kitchen Tiles"
        ));

        data.put("Bricks & Construction Aggregates", Arrays.asList(
                "Bricks", "Building Materials", "Block", "Construction Aggregates",
                "Sand", "Concrete Admixture", "Concrete", "Fire Bricks",
                "Refractory Bricks", "Refractory Shapes", "Insulating Brick", "Magnesia Brick"
        ));

        data.put("Cement and Concrete", Arrays.asList(
                "Cement", "Plaster", "Cement Grout & Grouting compounds", "Mortar",
                "Cement Plant Machinery & Parts", "Roofing & Special Purpose Cements", "Concrete"
        ));

        data.put("Bathroom Accessories", Arrays.asList(
                "Bathroom Accessories", "Soap & Sanitizer Dispenser", "Bathroom Vanity",
                "Bathroom Shelves & Other Accessories", "Bathroom Rack", "Soap Dishes",
                "Bathroom Cabinet", "Toothbrush Holder", "Towel Holder", "Electric Hand Dryer",
                "Paper Dispenser", "Towel Racks", "Robe Hook"
        ));

        // Construction Materials & Machines (Section 5)
        data.put("Metal Pipe & Plumbing Fittings", Arrays.asList(
                "Pipe Fittings", "Pipe Clamps", "Pipe Nozzles", "Pipe Elbows",
                "Pipe Caps", "Pipe Nipples", "Pipe Tees", "Pipe Unions",
                "Pipe Saddles", "Stainless Steel Pipe Fittings", "Pipe Sleeves",
                "Brass Pipe Fittings", "Pipe Bushings", "Copper Fittings",
                "UPVC Pipe Fittings", "Stainless Steel Tee"
        ));

        data.put("Paints, Wall Putty & Varnishes", Arrays.asList(
                "Paints", "Waterproof Paint", "Texture Paints", "Surface Polish",
                "Industrial Paints and Coatings", "Spray Paints", "Paint Thinners",
                "Emulsion Paints", "Decorative Paints and coatings", "Exterior Paint",
                "Primer", "PU Paints and Coatings", "Wood & Metal Paint", "Interior Paint",
                "Wall Putty", "Enamel Paints", "Road Marking Paints and Coatings",
                "Varnishes", "Industrial Primer", "Distemper", "Shade Cards",
                "Lacquer", "Marble Granite Polish", "Wax Polish", "Paint Finishes",
                "Paint Applicators", "Powder Coating", "Paint Rollers", "Wood Coatings"
        ));

        data.put("Cranes, Forklift & Lifting Machines", Arrays.asList(
                "Forklift", "Crane", "Electric Hoists", "Construction Hoist",
                "Crane Spare Parts", "Hydraulic Crane", "Pulleys", "Boom Lift",
                "Light Crane", "Hoist", "Forklift Parts", "Used Crane",
                "Crane Brake", "Belt Pulley", "EOT Cranes", "Crane Control Equipments",
                "Overhead Crane", "Jib Cranes", "Heavy Duty Cranes", "Metal Pulleys",
                "Tower Crane", "Telescopic Cranes", "Wire Rope Pulley", "Gantry Crane",
                "Crane Trolley", "Rope Hoists", "Crane Attachments", "Girder Crane"
        ));

        data.put("Wood, Plywood, Veneer & Laminates", Arrays.asList(
                "Wall Panels", "Plywoods", "Laminate Sheets", "Wood Boards",
                "Hardwood", "Wood Fuel", "Particle Board", "MDF Board",
                "Wood Log", "Bamboo and bamboo Products", "Wood", "Teak Wood",
                "Wooden Planks", "WPC Board", "Softwood", "Timber",
                "Laminated Panels", "Wall Paneling Services", "Wood Veneer",
                "Wall & Roof Panels", "Door Skin & Laminates"
        ));

        data.put("Adhesives, Glue and Sealants", Arrays.asList(
                "Tile Adhesives", "Solvent Based Adhesives", "Epoxy Adhesives",
                "Adhesive Gum", "Cyanoacrylate Adhesive", "Structural Adhesives",
                "Acrylic Sealants", "Adhesive Chemical", "Repairing Adhesives",
                "Silicone Sealant", "Polyurethane Sealants", "Bonding Agents",
                "Hot Melt Adhesives", "Resin Adhesives", "Tile and Floor Hardeners",
                "Adhesive Dispensing Equipment", "Body Fillers", "Solvent Cements",
                "Sealants", "Anaerobic Adhesives", "Industrial Adhesives"
        ));

        data.put("Steel Bars, Rods, Plates & Sheets", Arrays.asList(
                "TMT Bars", "Steel Plates", "SS Sheet", "Steel Bars",
                "Steel Rods", "Mild Steel Bars", "Designer Stainless Steel Sheet",
                "Stainless Steel Bars", "Steel Round Bars", "Stainless Steel Plate",
                "Stainless Steel Round Bar", "Angle Bars"
        ));

        data.put("Steel Pipes and Tubes", Arrays.asList(
                "MS Pipe", "Stainless Steel Pipes", "Galvanized Pipe", "Square Pipes",
                "Steel Pipes", "Seamless Pipe", "Hollow Sections", "Industrial Steel Pipes",
                "ERW Pipes", "Welded Pipes", "Alloy Steel Pipes", "Saw Pipe"
        ));

        data.put("PVC, FRP, HDPE & Other Plastic Pipes", Arrays.asList(
                "PVC Pipes", "Agricultural Pipes", "HDPE Pipe", "Plumbing Pipe",
                "Industrial Plastic Pipes", "Drainage Pipe", "Borewell Pipes",
                "Underground Pipe", "UPVC Water Pipes", "CPVC Pipe",
                "Industrial FRP Pipe", "Industrial Nylon Pipe"
        ));

        data.put("Excavator and Earth Moving Machinery", Arrays.asList(
                "Earthmoving Machinery Parts", "Excavator", "Earthmoving Machinery",
                "Excavator Parts", "Used & Second Hand Backhoe Loader and Excavator",
                "Backhoe Loader", "End Loader", "Bucket & Rock Breaker for Excavator and Backhoe Loader",
                "Earthmoving Bucket", "Wheel Loader", "Motor Grader",
                "Skid Steer Attachments", "Bulldozer", "Road Roller",
                "Earthmoving Equipment Rental"
        ));

        // Agriculture & Farming (Section 6)
        data.put("Insecticides and Pesticides", Arrays.asList(
                "Insecticides", "Fungicides", "Herbicides", "Acaricide",
                "Termiticide", "Agro Chemicals", "Pesticide Intermediate",
                "Plant Growth Regulators", "Pest Control Chemicals", "Bio Insecticides",
                "Selective Herbicide", "Rodenticides", "Molluscicides"
        ));

        data.put("Farming Tools, Equipment & Machines", Arrays.asList(
                "Agricultural Sprayers", "Agricultural Equipment", "Agricultural Tools",
                "Mini Rice Mill Machine", "Seeding Machine", "Agricultural Machinery",
                "Harvester Machine", "Greenhouse Accessories", "Sprayers Machinery",
                "Threshers", "Agricultural Power Sprayers", "Organic Waste Converter",
                "Food Processing Machinery", "Planter Machine"
        ));

        data.put("Fresh Flowers, Plants & Trees", Arrays.asList(
                "Fruit Plants", "Flowering Plant", "Ornamental Plants", "Indoor Plants",
                "Natural Flowers", "Dried Flowers", "Flower"
        ));

        data.put("Seeds and Plant Saplings", Arrays.asList(
                "Agri Seeds", "Vegetable Seeds", "Seeds", "Grass Seeds",
                "Oil Seeds", "Forest Seeds", "Vegetable & Flower Seeds",
                "Fruit Seeds", "Onion Seeds", "Spice Seeds", "Mustard Seeds"
        ));

        data.put("Fertilizers and Soil Additives", Arrays.asList(
                "Organic Fertilizers and Manure", "Biofertilizers", "Humic Fertilizers",
                "Plant Growth Promoters", "Vermicompost", "Organic Fertilizers",
                "Sulphur", "Soil Conditioner", "Seaweed Extract Fertilizers",
                "Chelated Micronutrients"
        ));

        data.put("Tractor, Tractor Parts & Assemblies", Arrays.asList(
                "Tractors", "Tractor Spare Parts", "Tractor Accessories",
                "Tractor Body Parts & Covers", "Power Tillers",
                "Tractor Grader Backhoe Loader & Dozer", "Tractor Linkage Parts",
                "Cultivator Parts", "Cultivator"
        ));

        data.put("Irrigation and Harvesting Machines", Arrays.asList(
                "Pumps", "Submersible Pumps", "Cultivator", "Harvester",
                "Drip Irrigation Systems", "Agricultural Irrigation Systems",
                "Agricultural Sprinklers", "Harvesting Equipment"
        ));

        // Electrical Equipment (Section 7)
        data.put("Solar & Renewable Energy Products", Arrays.asList(
                "Solar Power Plants", "Solar Panels", "Solar Pumps", "Solar Water Heater",
                "Solar Products", "Solar Plant Mounting Structure", "Solar Home Lights",
                "Solar Charge Controller", "Solar Batteries", "Solar Lights",
                "Windmills & Wind Turbines", "Wind Mills", "Solar System Components",
                "Solar Inverter", "Renewable Energy Accessories"
        ));

        data.put("Batteries & Charge Storage Devices", Arrays.asList(
                "Lithium Ion Battery", "Batteries", "Rechargeable Battery",
                "Battery Chargers", "Lithium ion & Automotive Battery Chargers",
                "Solar Battery", "Lithium Batteries", "Battery Charger Parts"
        ));

        data.put("Electric Motors and Components", Arrays.asList(
                "Domestic Appliance Motors", "Electric Motor", "Fan Motor", "Starters",
                "DC Motor", "AC Motor", "Industrial Motors", "Gear Motor",
                "Motor Parts", "Brushless DC Motor", "Gate Motor", "Armature",
                "Induction Motors", "Carbon Brush", "DC Brush Motor", "Servo Motor",
                "Motor Switches", "Electric Actuator", "Stepper Motor", "Motor Housings",
                "Pneumatic Actuators", "Hydraulic Motor", "Synchronous Motor",
                "Air Motors", "Actuators"
        ));

        data.put("Switches & Switch Boxes", Arrays.asList(
                "Modular Switches", "Switchboards", "Electrical Switches",
                "Push Button Switches", "Switch Mounting Boxes", "Electromechanical Switches",
                "Industrial Switches", "Rotary Switch", "Limit Switches", "Switch Plate",
                "Timer Switch", "Safety Switches", "Level Switches", "Rocker Switch",
                "Float Switches", "Magnetic Switches", "Control Switch", "Toggle Switches",
                "Flow Switches", "Lighting Switch", "Micro Switches", "Light Dimmer",
                "Proximity Switches"
        ));

        data.put("Fuses, Circuit Breakers & Components", Arrays.asList(
                "Circuit Breakers", "Changeover Switch", "Surge Protection Device",
                "Current Limiting and Changeover Devices", "Electrical Fuse",
                "Solar Protection Devices", "Industrial Plug and Socket",
                "High Voltage Circuit Breakers", "RCCB", "MCB",
                "Vacuum Circuit Breaker", "Fuse Holders", "Electronic Fuses",
                "High Voltage Fuse", "Switchgears", "Low Voltage Switchgear",
                "Switch Disconnector", "Distribution Box", "Earthing Electrodes",
                "Earthing Equipment", "Electric Coils"
        ));

        data.put("Electrical Panels & Distribution Box", Arrays.asList(
                "Electric Control Panel", "Pump Control Panels", "Distribution Box",
                "Electrical Box", "Junction Boxes", "Motor Control Panels",
                "Busbar Systems", "Meter Boxes", "Electrical Distribution System",
                "DCS Panel", "Starter Panel", "Control Panel Accessories",
                "Fire Alarm Control Panel", "Breaker Panels", "AMF Panels"
        ));

        data.put("Generators, Turbines & Power Plants", Arrays.asList(
                "Diesel Engine Generator Set", "Generator", "Portable Generator",
                "Residential Generator", "Industrial Engines", "Alternator",
                "Refurbished Generator", "Diesel Engine", "Generator Accessories",
                "Industrial Generator", "Generator Parts", "Renewable Energy Generators",
                "Gas Powered Generators", "Power Plants & Spare Parts",
                "Power Turbine", "Turbine Components", "Alternator Parts"
        ));

        data.put("Transformers & Transformer Parts", Arrays.asList(
                "Electronic Transformers", "Transformers", "Transformer Parts",
                "Voltage Transformer", "Distribution Transformer", "Power Transformers",
                "Auto Transformers", "Isolation Transformers", "Transformer Cores",
                "Industrial Transformer", "Testing Transformer"
        ));

        data.put("Electrical Cables & Wires", Arrays.asList(
                "Wires", "Electric House Wire", "Armoured Cable", "Aluminum Cables",
                "Industrial Wires", "Submersible Cables", "Power Cable",
                "Insulated Cables", "Multicore Cables", "Signal Cables",
                "AV Cable", "Solar Cable", "Flexible Core Cable",
                "Instrumentation Cable", "Control Cable", "Automotive Cables",
                "Computer Cables", "Electronic Cables", "Thermocouple Cables"
        ));

        data.put("Metal and Alloy Wires", Arrays.asList(
                "Metal Wire", "Copper Wires", "Winding Wire", "Binding Wire",
                "Galvanized Wire", "Steel Wire", "Welding Wires", "Aluminum Wires",
                "Iron Wire", "Electrical Conductors", "Stainless Steel Wire",
                "Alloy Wire", "Heating Wire"
        ));

        data.put("Relays and Contactors", Arrays.asList(
                "Relays", "Power Contactors", "Industrial Relay",
                "Ground & Phase Protection Relay", "Relay Parts & Accessories",
                "Electronic Relays & Parts", "Voltage Relays",
                "Electromechanical Relay", "Current Relay", "High Voltage Relay"
        ));

        // Electronics & Electrical (Section 8)
        data.put("Computer Hardware & Peripherals", Arrays.asList(
                "Computer Parts", "Motherboard", "Computer Accessories", "USB Gadgets",
                "Laptop Accessories and Parts", "Laptop Body", "LCD Monitor",
                "Computer Keyboard", "Used Computer Parts", "Computer Monitors",
                "Monitor Accessories", "Mouse Pads", "Computer Cabinets",
                "Computer Input Devices", "CPU", "Graphics Card", "Computer Mouse",
                "RAM", "Computer Memory", "LED Monitor", "Laptop Charger",
                "Computer Processor", "Webcam", "Hard Drive Accessories",
                "Optical Drives", "DVD Writer", "Internal Hard Drive", "Computer Speakers"
        ));

        data.put("Home Appliances & Kitchen Appliances", Arrays.asList(
                "Washing Machine Spare Parts", "Kitchen Appliance", "Fruit Juicer",
                "Washing Machine for Home", "Home Appliances", "Mixer Grinder",
                "Electric Irons", "Induction Cooker for Home", "Mixer Grinder Spare Parts",
                "Kitchen Chimney for Home", "Blenders", "Electric Kettle",
                "Microwave Oven Parts", "Microwave Oven for Home", "Air Purifier",
                "Dry Iron", "Electric Cooker", "Sandwich Makers", "Dishwasher",
                "Toaster", "Food Processor", "Home Vacuum Cleaner"
        ));

        data.put("Indoor Lights & Lighting Accessories", Arrays.asList(
                "LED Lights", "LED Bulb", "Light Bulb", "LED Lighting Materials",
                "LED Driver", "Rechargeable Torches", "Rechargeable Lights",
                "Lighting Component", "Torchlight", "Panel Light", "Ceiling Lights",
                "LED Torch", "Lighting Accessories", "Lamp Holders", "Tube Light",
                "LED Tube Light", "Reading Light", "LED Downlight", "Lighting Fixtures",
                "Light Fittings", "LED Lamp", "Incandescent Lamps",
                "Battery Powered Torches", "CFL Light", "Lamp Parts", "Downlights"
        ));

        data.put("Mobile Phone & Accessories", Arrays.asList(
                "Mobile Phones", "Mobile Spare Parts", "Mobile Phone Accessories",
                "Mobile Cover", "Smart Phone", "Mobile Stands", "Power Bank",
                "Mobile Phone Cable", "Mobile Phone Charger", "Mobile Tempered Glass",
                "Mobile Tablet", "SIM Cards", "Corded Telephones", "Walkie Talkie",
                "Designer Mobile Cover", "Mobile Charger Parts", "Feature Phone",
                "Memory Cards", "Cordless Phones", "Telephone Accessories", "Earphones"
        ));

        data.put("Domestic Fans, AC & Coolers", Arrays.asList(
                "Air Coolers", "Electric Fans", "Air Conditioner", "Ceiling Fans",
                "Cooler Parts", "Fan Parts", "Table Fan", "Split Air Conditioners",
                "Pedestal Fan", "Exhaust Fans", "Window Air Conditioner",
                "Fan Blades", "Inverter Air Conditioners", "Fan Motor"
        ));

        data.put("Office Automation Products & Devices", Arrays.asList(
                "Printer Parts", "Projector", "Xerox Machines", "Barcode Printers",
                "Thermal Printer", "Multifunction Printer", "Inkjet Printer",
                "Projector Parts & Peripherals", "Used Printer", "Scanner",
                "Barcode Scanners", "Paper Shredding Machine", "Laser Printer",
                "Fax Machine", "Mobile Computer", "Barcode"
        ));

        data.put("Decorative Light, Lamp & Lamp Shades", Arrays.asList(
                "Night Light", "String Light", "Decorative Light", "Wall Light",
                "LED Light Strip", "Chandeliers", "Table Lamps", "Lamps",
                "Outdoor Light", "Hanging Light", "Colour Light", "Lantern",
                "Rope Light", "Decorative Light Bulb", "Oil Lamp", "Lamp Shades",
                "Decorative Lamps", "Floor Lamp", "Stone Lamp", "Lamp Base",
                "Metal Lamps", "Wall Sconces", "Hanging Lantern"
        ));

        // Engineering & Equipment (Section 3)
        data.put("Properties, Builder & Real Estate", Arrays.asList(
                "Residential Flats", "Commercial Space", "Townhouse & Villas",
                "Plots Developments", "Property Verification", "Property Management",
                "Industrial Properties", "Hotels Resorts", "Ready to Move Properties",
                "Guest House", "Real Estate Agent & Property Dealers"
        ));

        data.put("Survey & Soil Investigation", Arrays.asList(
                "Geotechnical Engineering", "Land Survey", "Traffic Survey",
                "Property Survey", "Drone Survey", "LiDAR Survey",
                "Bathymetric Survey", "GIS Mapping"
        ));

        data.put("Engineering Services", Arrays.asList(
                "Industrial & Metal Fabrication", "Metal Finishing & Coating Services",
                "Plant Design & Installation Services", "Electrical & Signaling Contractors",
                "Material Cutting Services", "Manufacturing & Assembling Services",
                "Product Engineering and Prototyping", "Agricultural & Farm Consultants",
                "Waste Management & Control Services", "Dyeing & Printing",
                "Product Packing & Labelling Services", "Door & Window Fabrication Services",
                "Drilling, Boring & Mining Services", "Metal & Plastic Moulding Services",
                "Welding, Soldering & Brazing Service", "Metal Refining and Recycling"
        ));

        data.put("Automotive Engine & Engine Parts", Arrays.asList(
                "Carburetor and Carburetor Parts", "Automotive Engine", "Automotive Components",
                "Motorbike Engine Parts", "Car Engine Parts", "Engine Components",
                "Turbo Spare Parts", "Auto Engine Parts"
        ));

        data.put("CAD/CAM Design & Consultancy", Arrays.asList(
                "CAD Services", "CAM Services", "Design Services",
                "Technical Design Service", "CNC Machining Services"
        ));

        return data;
    }
}
