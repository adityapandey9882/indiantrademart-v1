# Micro Categories Seeding Guide

## Overview
This document explains how to seed micro-categories into the Indian Trade Mart database from the PDF data provided.

## Files Created
- `V2__Seed_Micro_Categories.sql` - Flyway migration file with micro-category SQL inserts

## Migration Status

### ✅ Completed Sections (Ready to Deploy)
- Properties, Builder & Real Estate (1.1-1.6) - 45 micro-categories
- Survey & Soil Investigation - Geotechnical Engineering (2.1) - 22 micro-categories
- Engineering Services:
  - Industrial & Metal Fabrication (3.1) - 12 micro-categories
  - Cranes, Forklift & Lifting Machines (3.18) - 28 micro-categories
  
**Total micro-categories in current migration: ~107**

### ⏳ Remaining Sections (Template for Manual Addition)
The migration file includes samples for other sections. Here's the pattern to follow for completing the rest:

#### 2.2 Land Survey
- Levelling Survey
- Geographic Information Systems
- Computational Fluid Dynamics Consulting
- Digital Mapping Service
- Climate Change Advisory Services
- Mine Survey Services
- Topographic Mapping Services
- Draft Survey Services
- Ventilation Survey
- Dgps Survey Services
- Drone Survey
- Site Survey Services
- Building Survey Services
- Layout Survey Service
- Contour Survey
- Underground Utilities Survey
- GPR Survey
- GPR Data Processing
- Water Level Survey
- Total Station Survey
- GPS Survey
- Demarcation Survey Services

#### 2.3 Traffic Survey
- Origin and Destination Survey
- ATCC-Automatic Traffic Counting & Classification Survey
- BBD-Benkelman Beam Deflection
- Axle Load Survey
- Parking survey
- Speed and delay survey
- Network Survey Vehicle NSV
- Retro Reflectivity Tests RR
- Falling Weight Deflectometer FWD
- Mobile Bridge Inspection Unit MBIU

*...and many more categories from Section 2.4-2.8 and Section 3 (Engineering Services)*

## How to Add More Categories

### Pattern for New Micro-Categories

```sql
-- Section: X.Y Sub-Category Name
INSERT INTO categories (name, slug, parent_category_id, category_level, is_active, created_at, updated_at) VALUES
('Micro Category 1', 'micro-category-1', 
  (SELECT id FROM categories WHERE name='Sub-Category Name' AND parent_category_id IN 
    (SELECT id FROM categories WHERE name='Main Category')), 2, 1, NOW(), NOW()),
('Micro Category 2', 'micro-category-2', 
  (SELECT id FROM categories WHERE name='Sub-Category Name' AND parent_category_id IN 
    (SELECT id FROM categories WHERE name='Main Category')), 2, 1, NOW(), NOW());
```

## Deployment Steps

### Option 1: Automatic (Recommended)
1. Ensure the SQL file is in: `src/main/resources/db/migration/V2__Seed_Micro_Categories.sql`
2. Run backend:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
3. Flyway will automatically detect and execute the migration
4. Check logs for: `Successfully validated 2 migration(s)`

### Option 2: Manual Execution
1. Connect to MySQL database:
   ```bash
   mysql -u root -p indiantrademart
   ```
2. Run the migration SQL file:
   ```bash
   source src/main/resources/db/migration/V2__Seed_Micro_Categories.sql;
   ```

## Verification

After migration, verify categories were inserted:

```sql
-- Count micro-categories by parent
SELECT name, COUNT(*) as micro_count 
FROM categories c
JOIN categories p ON c.parent_category_id = p.id
WHERE c.category_level = 2
GROUP BY c.parent_category_id
ORDER BY micro_count DESC;

-- View all micro-categories for a specific sub-category
SELECT id, name, slug FROM categories 
WHERE parent_category_id = (SELECT id FROM categories WHERE name='Residential Flats' LIMIT 1)
AND category_level = 2;
```

## Frontend Impact

Once micro-categories are seeded:
- ✅ Micro-category dropdown will populate when sub-category is selected
- ✅ Product form will show available micro-categories
- ✅ No red error when micro-categories exist
- ✅ Users can select micro-category for product listings

## Notes

1. **Slug Generation**: Slugs are auto-generated from category names (lowercase, hyphens for spaces)
2. **Category Level**: Level 2 = micro-categories (Level 0 = main, Level 1 = sub)
3. **Parent ID**: Determined by querying existing sub-categories
4. **Duplicate Prevention**: Slugs must be unique - if conflicts occur, rename slug

## Remaining Work

To complete all micro-categories from the PDF:
1. Extract remaining sections (2.4-2.8, 3.2-3.36)
2. Follow the INSERT pattern above
3. Add to V2__Seed_Micro_Categories.sql
4. Test with each section before final deployment

## Support

For issues:
- Check Flyway migration logs: `logs/application.log`
- Verify MySQL connection in `application.properties`
- Ensure sub-categories exist before inserting micro-categories
