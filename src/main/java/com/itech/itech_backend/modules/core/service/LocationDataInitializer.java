package com.itech.itech_backend.modules.core.service;

import com.itech.itech_backend.modules.core.model.Location;
import com.itech.itech_backend.modules.core.repository.LocationRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Seeds a fixed list of Indian City/State locations into the `locations` table.
 *
 * This runs on application startup after Hibernate has aligned the schema.
 * It is idempotent: if a (state, city, pincode) combination already exists,
 * it will not insert a duplicate. This ensures that even if the database is
 * dropped and re-migrated, these base locations will be re-created.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class LocationDataInitializer {

    private final LocationRepository locationRepository;

    private static final String DEFAULT_COUNTRY = "India";
    // We don't have real pincodes in the master list, so use a placeholder
    private static final String DEFAULT_PINCODE = "000000";

    @PostConstruct
    @Transactional
    public void init() {
        seedIndianLocations();
    }

    @Transactional
    public void seedIndianLocations() {
        List<CityState> locations = new ArrayList<>();

        // Andhra Pradesh
        locations.add(new CityState("Visakhapatnam", "Andhra Pradesh"));
        locations.add(new CityState("Vijayawada", "Andhra Pradesh"));
        locations.add(new CityState("Guntur", "Andhra Pradesh"));
        locations.add(new CityState("Nellore", "Andhra Pradesh"));
        locations.add(new CityState("Kurnool", "Andhra Pradesh"));
        locations.add(new CityState("Kakinada", "Andhra Pradesh"));
        locations.add(new CityState("Rajamahendravaram", "Andhra Pradesh"));
        locations.add(new CityState("Kadapa", "Andhra Pradesh"));
        locations.add(new CityState("Mangalagiri-Tadepalli", "Andhra Pradesh"));
        locations.add(new CityState("Tirupati", "Andhra Pradesh"));
        locations.add(new CityState("Anantapuram", "Andhra Pradesh"));
        locations.add(new CityState("Ongole", "Andhra Pradesh"));
        locations.add(new CityState("Vizianagaram", "Andhra Pradesh"));
        locations.add(new CityState("Eluru", "Andhra Pradesh"));
        locations.add(new CityState("Proddatur", "Andhra Pradesh"));
        locations.add(new CityState("Nandyal", "Andhra Pradesh"));
        locations.add(new CityState("Adoni", "Andhra Pradesh"));
        locations.add(new CityState("Madanapalle", "Andhra Pradesh"));
        locations.add(new CityState("Machilipatnam", "Andhra Pradesh"));
        locations.add(new CityState("Tenali", "Andhra Pradesh"));
        locations.add(new CityState("Chittoor", "Andhra Pradesh"));
        locations.add(new CityState("Hindupur", "Andhra Pradesh"));
        locations.add(new CityState("Srikakulam", "Andhra Pradesh"));
        locations.add(new CityState("Bhimavaram", "Andhra Pradesh"));
        locations.add(new CityState("Tadepalligudem", "Andhra Pradesh"));
        locations.add(new CityState("Guntakal", "Andhra Pradesh"));
        locations.add(new CityState("Dharmavaram", "Andhra Pradesh"));
        locations.add(new CityState("Gudivada", "Andhra Pradesh"));
        locations.add(new CityState("Narasaraopet", "Andhra Pradesh"));
        locations.add(new CityState("Kadiri", "Andhra Pradesh"));
        locations.add(new CityState("Tadipatri", "Andhra Pradesh"));
        locations.add(new CityState("Chilakaluripet", "Andhra Pradesh"));

        // Arunachal Pradesh
        locations.add(new CityState("Papum Pare", "Arunachal Pradesh"));
        locations.add(new CityState("Changlang", "Arunachal Pradesh"));
        locations.add(new CityState("Lohit", "Arunachal Pradesh"));
        locations.add(new CityState("Siang", "Arunachal Pradesh"));
        locations.add(new CityState("Tirap", "Arunachal Pradesh"));
        locations.add(new CityState("Namsai", "Arunachal Pradesh"));
        locations.add(new CityState("Kurung Kumey", "Arunachal Pradesh"));
        locations.add(new CityState("Kameng", "Arunachal Pradesh"));
        locations.add(new CityState("Subansiri", "Arunachal Pradesh"));

        // Assam
        locations.add(new CityState("Guwahati", "Assam"));
        locations.add(new CityState("Silchar", "Assam"));
        locations.add(new CityState("Dibrugarh", "Assam"));
        locations.add(new CityState("Jorhat", "Assam"));
        locations.add(new CityState("Tinsukia", "Assam"));
        locations.add(new CityState("Tezpur", "Assam"));

        // Bihar
        locations.add(new CityState("Patna", "Bihar"));
        locations.add(new CityState("Gaya", "Bihar"));
        locations.add(new CityState("Bhagalpur", "Bihar"));
        locations.add(new CityState("Muzaffarpur", "Bihar"));
        locations.add(new CityState("Purnia", "Bihar"));
        locations.add(new CityState("Darbhanga", "Bihar"));
        locations.add(new CityState("Bihar Sharif", "Bihar"));
        locations.add(new CityState("Sasaram", "Bihar"));
        locations.add(new CityState("Arrah", "Bihar"));
        locations.add(new CityState("Samastipur", "Bihar"));
        locations.add(new CityState("Begusarai", "Bihar"));
        locations.add(new CityState("Katihar", "Bihar"));
        locations.add(new CityState("Bettiah", "Bihar"));
        locations.add(new CityState("Motihari", "Bihar"));
        locations.add(new CityState("Saharsa", "Bihar"));
        locations.add(new CityState("Munger", "Bihar"));
        locations.add(new CityState("Chhapra", "Bihar"));
        locations.add(new CityState("Siwan", "Bihar"));
        locations.add(new CityState("Nawada", "Bihar"));
        locations.add(new CityState("Sitamarhi", "Bihar"));

        // Chhattisgarh
        locations.add(new CityState("Raipur", "Chhattisgarh"));
        locations.add(new CityState("Bhilai", "Chhattisgarh"));
        locations.add(new CityState("Bilaspur", "Chhattisgarh"));
        locations.add(new CityState("Korba", "Chhattisgarh"));
        locations.add(new CityState("Rajnandgaon", "Chhattisgarh"));
        locations.add(new CityState("Raigarh district", "Chhattisgarh"));
        locations.add(new CityState("Jagdalpur", "Chhattisgarh"));
        locations.add(new CityState("Ambikapur", "Chhattisgarh"));
        locations.add(new CityState("Chirmiri", "Chhattisgarh"));
        locations.add(new CityState("Dhamtari", "Chhattisgarh"));
        locations.add(new CityState("Mahasamund", "Chhattisgarh"));

        // Goa
        locations.add(new CityState("Ponda", "Goa"));
        locations.add(new CityState("Panaji", "Goa"));
        locations.add(new CityState("Mormugao", "Goa"));
        locations.add(new CityState("Margao", "Goa"));
        locations.add(new CityState("Mapusa", "Goa"));
        locations.add(new CityState("Curchorem", "Goa"));

        // Gujarat
        locations.add(new CityState("Ahmedabad", "Gujarat"));
        locations.add(new CityState("Surat", "Gujarat"));
        locations.add(new CityState("Vadodara", "Gujarat"));
        locations.add(new CityState("Rajkot", "Gujarat"));
        locations.add(new CityState("Bhavnagar", "Gujarat"));
        locations.add(new CityState("Jamnagar", "Gujarat"));
        locations.add(new CityState("Junagadh", "Gujarat"));
        locations.add(new CityState("Gandhinagar", "Gujarat"));
        locations.add(new CityState("Anand", "Gujarat"));
        locations.add(new CityState("Navsari", "Gujarat"));
        locations.add(new CityState("Surendranagar", "Gujarat"));
        locations.add(new CityState("Morbi", "Gujarat"));
        locations.add(new CityState("Gandhidham", "Gujarat"));
        locations.add(new CityState("Nadiad", "Gujarat"));
        locations.add(new CityState("Bharuch", "Gujarat"));
        locations.add(new CityState("Porbandar", "Gujarat"));
        locations.add(new CityState("Mehsana", "Gujarat"));
        locations.add(new CityState("Bhuj", "Gujarat"));
        locations.add(new CityState("Veraval", "Gujarat"));
        locations.add(new CityState("Vapi", "Gujarat"));
        locations.add(new CityState("Valsad", "Gujarat"));
        locations.add(new CityState("Godhra", "Gujarat"));
        locations.add(new CityState("Palanpur", "Gujarat"));
        locations.add(new CityState("Kalol", "Gujarat"));
        locations.add(new CityState("Botad", "Gujarat"));
        locations.add(new CityState("Amreli", "Gujarat"));
        locations.add(new CityState("Gondal", "Gujarat"));
        locations.add(new CityState("Jetpur", "Gujarat"));
        locations.add(new CityState("Deesa", "Gujarat"));

        // Haryana
        locations.add(new CityState("Faridabad", "Haryana"));
        locations.add(new CityState("Gurugram", "Haryana"));
        locations.add(new CityState("Panipat", "Haryana"));
        locations.add(new CityState("Ambala", "Haryana"));
        locations.add(new CityState("Yamunanagar", "Haryana"));
        locations.add(new CityState("Rohtak", "Haryana"));
        locations.add(new CityState("Hisar", "Haryana"));
        locations.add(new CityState("Karnal", "Haryana"));
        locations.add(new CityState("Sonipat", "Haryana"));
        locations.add(new CityState("Panchkula", "Haryana"));
        locations.add(new CityState("Sirsa", "Haryana"));
        locations.add(new CityState("Bhiwani", "Haryana"));
        locations.add(new CityState("Bahadurgarh Jhajjar", "Haryana"));
        locations.add(new CityState("Jind", "Haryana"));
        locations.add(new CityState("Thanesar Kurukshetra", "Haryana"));
        locations.add(new CityState("Kaithal", "Haryana"));
        locations.add(new CityState("Rewari", "Haryana"));

        // Madhya Pradesh
        locations.add(new CityState("Ujjain", "Madhya Pradesh"));
        locations.add(new CityState("Sagar", "Madhya Pradesh"));
        locations.add(new CityState("Dewas", "Madhya Pradesh"));
        locations.add(new CityState("Satna", "Madhya Pradesh"));
        locations.add(new CityState("Ratlam", "Madhya Pradesh"));
        locations.add(new CityState("Rewa", "Madhya Pradesh"));
        locations.add(new CityState("Katni", "Madhya Pradesh"));
        locations.add(new CityState("Singrauli", "Madhya Pradesh"));
        locations.add(new CityState("Burhanpur", "Madhya Pradesh"));
        locations.add(new CityState("Morena", "Madhya Pradesh"));
        locations.add(new CityState("Khandwa", "Madhya Pradesh"));
        locations.add(new CityState("Bhind", "Madhya Pradesh"));
        locations.add(new CityState("Chhindwara", "Madhya Pradesh"));
        locations.add(new CityState("Guna", "Madhya Pradesh"));
        locations.add(new CityState("Shivpuri", "Madhya Pradesh"));
        locations.add(new CityState("Vidisha", "Madhya Pradesh"));
        locations.add(new CityState("Chhatarpur", "Madhya Pradesh"));
        locations.add(new CityState("Damoh", "Madhya Pradesh"));
        locations.add(new CityState("Mandsaur", "Madhya Pradesh"));
        locations.add(new CityState("Khargone", "Madhya Pradesh"));
        locations.add(new CityState("Neemuch", "Madhya Pradesh"));
        locations.add(new CityState("Pithampur Dhar", "Madhya Pradesh"));
        locations.add(new CityState("Narmadapuram", "Madhya Pradesh"));
        locations.add(new CityState("Itarsi Narmadapuram", "Madhya Pradesh"));
        locations.add(new CityState("Sehore", "Madhya Pradesh"));
        locations.add(new CityState("Betul", "Madhya Pradesh"));
        locations.add(new CityState("Seoni", "Madhya Pradesh"));
        locations.add(new CityState("Datia", "Madhya Pradesh"));
        locations.add(new CityState("Nagda Ujjain", "Madhya Pradesh"));
        locations.add(new CityState("Shahdol", "Madhya Pradesh"));

        // Maharashtra
        locations.add(new CityState("Mumbai", "Maharashtra"));
        locations.add(new CityState("Pune", "Maharashtra"));
        locations.add(new CityState("Nagpur", "Maharashtra"));
        locations.add(new CityState("Thane", "Maharashtra"));
        locations.add(new CityState("Pimpri-Chinchwad", "Maharashtra"));
        locations.add(new CityState("Nashik", "Maharashtra"));
        locations.add(new CityState("Kalyan-Dombivli", "Maharashtra"));
        locations.add(new CityState("Vasai-Virar-Palghar", "Maharashtra"));
        locations.add(new CityState("Aurangabad", "Maharashtra"));
        locations.add(new CityState("Navi Mumbai", "Maharashtra"));
        locations.add(new CityState("Solapur", "Maharashtra"));
        locations.add(new CityState("Mira-Bhayandar", "Maharashtra"));
        locations.add(new CityState("Jalgaon", "Maharashtra"));
        locations.add(new CityState("Dhule", "Maharashtra"));
        locations.add(new CityState("Amravati", "Maharashtra"));
        locations.add(new CityState("Nanded-Waghala", "Maharashtra"));
        locations.add(new CityState("Kolhapur", "Maharashtra"));
        locations.add(new CityState("Ulhasnagar-Thane", "Maharashtra"));
        locations.add(new CityState("Sangli", "Maharashtra"));
        locations.add(new CityState("Malegaon-Nashik", "Maharashtra"));
        locations.add(new CityState("Akola", "Maharashtra"));
        locations.add(new CityState("Latur", "Maharashtra"));
        locations.add(new CityState("Bhiwandi-Nizampur", "Maharashtra"));
        locations.add(new CityState("Ahmednagar", "Maharashtra"));
        locations.add(new CityState("Chandrapur", "Maharashtra"));
        locations.add(new CityState("Parbhani", "Maharashtra"));
        locations.add(new CityState("Ichalkaranji-Kolhapur", "Maharashtra"));
        locations.add(new CityState("Jalna", "Maharashtra"));
        locations.add(new CityState("Ambarnath-Thane", "Maharashtra"));
        locations.add(new CityState("Bhusawal-Jalgaon", "Maharashtra"));
        locations.add(new CityState("Panvel", "Maharashtra"));
        locations.add(new CityState("Badlapur-Thane", "Maharashtra"));
        locations.add(new CityState("Beed", "Maharashtra"));
        locations.add(new CityState("Gondia", "Maharashtra"));
        locations.add(new CityState("Satara", "Maharashtra"));
        locations.add(new CityState("Barshi-Solapur", "Maharashtra"));
        locations.add(new CityState("Yavatmal", "Maharashtra"));
        locations.add(new CityState("Achalpur-Amravati", "Maharashtra"));
        locations.add(new CityState("Osmanabad", "Maharashtra"));
        locations.add(new CityState("Nandurbar", "Maharashtra"));
        locations.add(new CityState("Wardha", "Maharashtra"));
        locations.add(new CityState("Udgir-Latur", "Maharashtra"));
        locations.add(new CityState("Hinganghat-Wardha", "Maharashtra"));

        // Manipur
        locations.add(new CityState("Bishnupur", "Manipur"));
        locations.add(new CityState("Thoubal", "Manipur"));
        locations.add(new CityState("Imphal", "Manipur"));
        locations.add(new CityState("Senapati", "Manipur"));
        locations.add(new CityState("Ukhrul", "Manipur"));
        locations.add(new CityState("Chandel", "Manipur"));
        locations.add(new CityState("Churachandpur", "Manipur"));
        locations.add(new CityState("Tamenglong", "Manipur"));
        locations.add(new CityState("Jiribam", "Manipur"));

        // Meghalaya
        locations.add(new CityState("Shillong", "Meghalaya"));
        locations.add(new CityState("East Garo Hills", "Meghalaya"));
        locations.add(new CityState("East Khasi Hills", "Meghalaya"));
        locations.add(new CityState("Jaintia Hills", "Meghalaya"));
        locations.add(new CityState("Ribhoi", "Meghalaya"));
        locations.add(new CityState("South Garo Hills", "Meghalaya"));
        locations.add(new CityState("West Garo Hills", "Meghalaya"));
        locations.add(new CityState("West Khasi Hills", "Meghalaya"));

        // Mizoram
        locations.add(new CityState("Aizawl", "Mizoram"));
        locations.add(new CityState("Champhai", "Mizoram"));
        locations.add(new CityState("Hnahthial", "Mizoram"));
        locations.add(new CityState("Khawzawl", "Mizoram"));
        locations.add(new CityState("Kolasib", "Mizoram"));
        locations.add(new CityState("Lawngtlai", "Mizoram"));
        locations.add(new CityState("Lunglei", "Mizoram"));
        locations.add(new CityState("Mamit", "Mizoram"));
        locations.add(new CityState("Saiha", "Mizoram"));
        locations.add(new CityState("Saitual", "Mizoram"));
        locations.add(new CityState("Serchhip", "Mizoram"));

        // Nagaland
        locations.add(new CityState("Ch3 c bcmoukedima".replace("\u000c3\u0000\u0000b", ""), "Nagaland")); // fallback for encoding
        locations.add(new CityState("Dimapur", "Nagaland"));
        locations.add(new CityState("Kohima", "Nagaland"));
        locations.add(new CityState("Mokokchung", "Nagaland"));
        locations.add(new CityState("Mon", "Nagaland"));
        locations.add(new CityState("Peren", "Nagaland"));
        locations.add(new CityState("Phek", "Nagaland"));
        locations.add(new CityState("Tuensang", "Nagaland"));
        locations.add(new CityState("Wokha", "Nagaland"));
        locations.add(new CityState("Z 0c f bcnheboto".replace("\u000c\u0000\u0000f", ""), "Nagaland"));

        // Odisha
        locations.add(new CityState("Bhubaneswar", "Odisha"));
        locations.add(new CityState("Cuttack", "Odisha"));
        locations.add(new CityState("Rourkela", "Odisha"));
        locations.add(new CityState("Berhampur", "Odisha"));
        locations.add(new CityState("Sambalpur", "Odisha"));
        locations.add(new CityState("Puri", "Odisha"));
        locations.add(new CityState("Balasore", "Odisha"));
        locations.add(new CityState("Bhadrak", "Odisha"));
        locations.add(new CityState("Baripada", "Odisha"));
        locations.add(new CityState("Paradeep", "Odisha"));

        // Punjab
        locations.add(new CityState("Ludhiana", "Punjab"));
        locations.add(new CityState("Amritsar", "Punjab"));
        locations.add(new CityState("Jalandhar", "Punjab"));
        locations.add(new CityState("Patiala", "Punjab"));
        locations.add(new CityState("Bathinda", "Punjab"));
        locations.add(new CityState("Mohali", "Punjab"));
        locations.add(new CityState("Moga", "Punjab"));
        locations.add(new CityState("Batala", "Punjab"));
        locations.add(new CityState("Pathankot", "Punjab"));
        locations.add(new CityState("Firozpur", "Punjab"));
        locations.add(new CityState("Abohar", "Punjab"));
        locations.add(new CityState("Malerkotla", "Punjab"));
        locations.add(new CityState("Khanna", "Punjab"));
        locations.add(new CityState("Phagwara", "Punjab"));
        locations.add(new CityState("Kapurthala", "Punjab"));
        locations.add(new CityState("Rajpura", "Punjab"));
        locations.add(new CityState("Muktsar", "Punjab"));
        locations.add(new CityState("Hoshiarpur", "Punjab"));
        locations.add(new CityState("Faridkot", "Punjab"));
        locations.add(new CityState("Barnala", "Punjab"));
        locations.add(new CityState("Mukerian", "Punjab"));

        // Rajasthan
        locations.add(new CityState("Jaipur", "Rajasthan"));
        locations.add(new CityState("Jodhpur", "Rajasthan"));
        locations.add(new CityState("Kota", "Rajasthan"));
        locations.add(new CityState("Bikaner", "Rajasthan"));
        locations.add(new CityState("Bhiwadi", "Rajasthan"));
        locations.add(new CityState("Udaipur", "Rajasthan"));
        locations.add(new CityState("Ajmer", "Rajasthan"));
        locations.add(new CityState("Bhilwara", "Rajasthan"));
        locations.add(new CityState("Alwar", "Rajasthan"));
        locations.add(new CityState("Sikar", "Rajasthan"));
        locations.add(new CityState("Bharatpur", "Rajasthan"));
        locations.add(new CityState("Pali", "Rajasthan"));
        locations.add(new CityState("Sri Ganganagar", "Rajasthan"));
        locations.add(new CityState("Beawar", "Rajasthan"));
        locations.add(new CityState("Baran", "Rajasthan"));
        locations.add(new CityState("Dhaulpur", "Rajasthan"));
        locations.add(new CityState("Tonk", "Rajasthan"));
        locations.add(new CityState("Kishangarh", "Rajasthan"));
        locations.add(new CityState("Hanumangarh", "Rajasthan"));

        // Sikkim
        locations.add(new CityState("Gangtok", "Sikkim"));
        locations.add(new CityState("Mangan", "Sikkim"));
        locations.add(new CityState("Namchi", "Sikkim"));
        locations.add(new CityState("Gyalshing", "Sikkim"));
        locations.add(new CityState("Pakyong", "Sikkim"));

        // Tamil Nadu
        locations.add(new CityState("Chennai", "Tamil Nadu"));
        locations.add(new CityState("Coimbatore", "Tamil Nadu"));
        locations.add(new CityState("Madurai", "Tamil Nadu"));
        locations.add(new CityState("Tiruchirappalli", "Tamil Nadu"));
        locations.add(new CityState("Salem", "Tamil Nadu"));
        locations.add(new CityState("Ambattur", "Tamil Nadu"));
        locations.add(new CityState("Tirunelveli", "Tamil Nadu"));
        locations.add(new CityState("Tiruppur", "Tamil Nadu"));
        locations.add(new CityState("Avadi", "Tamil Nadu"));
        locations.add(new CityState("Tiruvottiyur", "Tamil Nadu"));
        locations.add(new CityState("Thoothukkudi", "Tamil Nadu"));
        locations.add(new CityState("Nagercoil", "Tamil Nadu"));
        locations.add(new CityState("Thanjavur", "Tamil Nadu"));
        locations.add(new CityState("Pallavaram", "Tamil Nadu"));
        locations.add(new CityState("Dindigul", "Tamil Nadu"));
        locations.add(new CityState("Vellore", "Tamil Nadu"));
        locations.add(new CityState("Tambaram", "Tamil Nadu"));
        locations.add(new CityState("Cuddalore", "Tamil Nadu"));
        locations.add(new CityState("Kancheepuram", "Tamil Nadu"));
        locations.add(new CityState("Alandur", "Tamil Nadu"));
        locations.add(new CityState("Erode", "Tamil Nadu"));
        locations.add(new CityState("Tiruvannamalai", "Tamil Nadu"));
        locations.add(new CityState("Kumbakonam", "Tamil Nadu"));
        locations.add(new CityState("Rajapalayam", "Tamil Nadu"));
        locations.add(new CityState("Kurichi", "Tamil Nadu"));
        locations.add(new CityState("Madavaram", "Tamil Nadu"));
        locations.add(new CityState("Pudukkottai", "Tamil Nadu"));
        locations.add(new CityState("Hosur", "Tamil Nadu"));
        locations.add(new CityState("Ambur", "Tamil Nadu"));
        locations.add(new CityState("Karaikkudi", "Tamil Nadu"));
        locations.add(new CityState("Neyveli", "Tamil Nadu"));
        locations.add(new CityState("Nagapattinam", "Tamil Nadu"));

        // Telangana
        locations.add(new CityState("Hyderbad", "Telangana"));
        locations.add(new CityState("Warangal", "Telangana"));
        locations.add(new CityState("Karimnagar", "Telangana"));
        locations.add(new CityState("Nizamabad", "Telangana"));
        locations.add(new CityState("Khammam", "Telangana"));
        locations.add(new CityState("Ramagundam", "Telangana"));
        locations.add(new CityState("Mahabubnagar", "Telangana"));
        locations.add(new CityState("Mancherial", "Telangana"));
        locations.add(new CityState("Nalgonda", "Telangana"));
        locations.add(new CityState("Adilabad", "Telangana"));
        locations.add(new CityState("Suryapet", "Telangana"));
        locations.add(new CityState("Miryalaguda", "Telangana"));
        locations.add(new CityState("Siddipet", "Telangana"));
        locations.add(new CityState("Jagtial", "Telangana"));
        locations.add(new CityState("Armoor", "Telangana"));

        // Tripura
        locations.add(new CityState("West Tripura", "Tripura"));
        locations.add(new CityState("North Tripura", "Tripura"));
        locations.add(new CityState("Gomati", "Tripura"));
        locations.add(new CityState("Unakoti", "Tripura"));
        locations.add(new CityState("Sipahijala", "Tripura"));

        // Uttar Pradesh
        locations.add(new CityState("Kanpur", "Uttar Pradesh"));
        locations.add(new CityState("Lucknow", "Uttar Pradesh"));
        locations.add(new CityState("Ghaziabad", "Uttar Pradesh"));
        locations.add(new CityState("Agra", "Uttar Pradesh"));
        locations.add(new CityState("Meerut", "Uttar Pradesh"));
        locations.add(new CityState("Varanasi", "Uttar Pradesh"));
        locations.add(new CityState("Prayagraj", "Uttar Pradesh"));
        locations.add(new CityState("Bareilly", "Uttar Pradesh"));
        locations.add(new CityState("Aligarh", "Uttar Pradesh"));
        locations.add(new CityState("Moradabad", "Uttar Pradesh"));
        locations.add(new CityState("Saharanpur", "Uttar Pradesh"));
        locations.add(new CityState("Gorakhpur", "Uttar Pradesh"));
        locations.add(new CityState("Noida", "Uttar Pradesh"));
        locations.add(new CityState("Firozabad", "Uttar Pradesh"));
        locations.add(new CityState("Jhansi", "Uttar Pradesh"));
        locations.add(new CityState("Muzaffarnagar", "Uttar Pradesh"));
        locations.add(new CityState("Mathura-Vrindavan", "Uttar Pradesh"));
        locations.add(new CityState("Budaun", "Uttar Pradesh"));
        locations.add(new CityState("Rampur", "Uttar Pradesh"));
        locations.add(new CityState("Shahjahanpur", "Uttar Pradesh"));
        locations.add(new CityState("Farrukhabad-Fatehgarh", "Uttar Pradesh"));
        locations.add(new CityState("Ayodhya", "Uttar Pradesh"));
        locations.add(new CityState("Maunath Bhanjan", "Uttar Pradesh"));
        locations.add(new CityState("Hapur", "Uttar Pradesh"));
        locations.add(new CityState("Etawah", "Uttar Pradesh"));
        locations.add(new CityState("Mirzapur-Vindhyachal", "Uttar Pradesh"));
        locations.add(new CityState("Bulandshahr", "Uttar Pradesh"));
        locations.add(new CityState("Sambhal", "Uttar Pradesh"));
        locations.add(new CityState("Amroha", "Uttar Pradesh"));
        locations.add(new CityState("Hardoi", "Uttar Pradesh"));
        locations.add(new CityState("Fatehpur", "Uttar Pradesh"));
        locations.add(new CityState("Raebareli", "Uttar Pradesh"));
        locations.add(new CityState("Orai", "Uttar Pradesh"));
        locations.add(new CityState("Sitapur", "Uttar Pradesh"));
        locations.add(new CityState("Bahraich", "Uttar Pradesh"));
        locations.add(new CityState("Modinagar", "Uttar Pradesh"));
        locations.add(new CityState("Unnao", "Uttar Pradesh"));
        locations.add(new CityState("Jaunpur", "Uttar Pradesh"));
        locations.add(new CityState("Lakhimpur", "Uttar Pradesh"));
        locations.add(new CityState("Hathras", "Uttar Pradesh"));
        locations.add(new CityState("Banda", "Uttar Pradesh"));
        locations.add(new CityState("Pilibhit", "Uttar Pradesh"));
        locations.add(new CityState("Barabanki", "Uttar Pradesh"));
        locations.add(new CityState("Khurja", "Uttar Pradesh"));
        locations.add(new CityState("Gonda", "Uttar Pradesh"));
        locations.add(new CityState("Mainpuri", "Uttar Pradesh"));
        locations.add(new CityState("Lalitpur", "Uttar Pradesh"));
        locations.add(new CityState("Etah", "Uttar Pradesh"));

        int createdCount = 0;
        for (CityState cs : locations) {
            // Use placeholder pincode to keep combinations unique
            if (!locationRepository.existsByStateAndCityAndPincode(cs.state, cs.city, DEFAULT_PINCODE)) {
                Location location = Location.builder()
                        .country(DEFAULT_COUNTRY)
                        .state(cs.state)
                        .city(cs.city)
                        // keep legacy `name` column populated for NOT NULL constraint
                        .name(cs.city + ", " + cs.state)
                        .pincode(DEFAULT_PINCODE)
                        .isActive(true)
                        .build();
                try {
                    locationRepository.save(location);
                    createdCount++;
                } catch (Exception e) {
                    log.warn("Failed to seed location {} - {}: {}", cs.city, cs.state, e.getMessage());
                }
            }
        }

        log.info("LocationDataInitializer: seeded {} Indian locations (if missing)", createdCount);
    }

    private static class CityState {
        final String city;
        final String state;

        CityState(String city, String state) {
            this.city = city;
            this.state = state;
        }
    }
}
