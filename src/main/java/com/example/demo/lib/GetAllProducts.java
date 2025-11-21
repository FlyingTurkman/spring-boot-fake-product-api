package com.example.demo.lib;

import java.util.List;

import com.example.demo.types.Product;
import com.example.demo.types.ProductRating;

public class GetAllProducts {
    

    public static List<Product> allProducts() {

        return List.of(
            new Product(1, "Fjallraven - Foldsack No. 1 Backpack, Fits 15 Laptops", 109.95f,
                "Your perfect pack for everyday use and walks in the forest. Stash your laptop (up to 15 inches) in the padded sleeve, your everyday",
                "men's clothing", "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png",
                new ProductRating(3.9f, 120)),
            new Product(2, "Mens Casual Premium Slim Fit T-Shirts ", 22.3f,
                "Slim-fitting style, contrast raglan long sleeve, three-button henley placket, light weight & soft fabric for breathable and comfortable wearing.",
                "men's clothing", "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_t.png",
                new ProductRating(4.1f, 259)),

            new Product(3, "Mens Cotton Jacket", 55.99f,
                "Great outerwear jackets for Spring/Autumn/Winter, suitable for many occasions, such as working, hiking, camping, traveling or other outdoors.",
                "men's clothing", "https://fakestoreapi.com/img/71li-ujtlUL._AC_UX679_t.png",
                new ProductRating(4.7f, 500)),

            new Product(4, "Mens Casual Slim Fit", 15.99f,
                "The color could be slightly different between on the screen and in practice. Please note that body builds vary by person.",
                "men's clothing", "https://fakestoreapi.com/img/71YXzeOuslL._AC_UY879_t.png",
                new ProductRating(2.1f, 430)),

            new Product(5, "John Hardy Women's Legends Naga Gold & Silver Dragon Station Chain Bracelet", 695f,
                "From our Legends Collection, the Naga was inspired by the mythical water dragon that protects the ocean's pearl.",
                "jewelery", "https://fakestoreapi.com/img/71pWzhdJNwL._AC_UL640_QL65_ML3_t.png",
                new ProductRating(4.6f, 400)),

            new Product(6, "Solid Gold Petite Micropave ", 168f,
                "Satisfaction Guaranteed. Return or exchange any order within 30 days.",
                "jewelery", "https://fakestoreapi.com/img/61sbMiUnoGL._AC_UL640_QL65_ML3_t.png",
                new ProductRating(3.9f, 70)),

            new Product(7, "White Gold Plated Princess", 9.99f,
                "Classic Created Wedding Engagement Solitaire Diamond Promise Ring for Her.",
                "jewelery", "https://fakestoreapi.com/img/71YAIFU48IL._AC_UL640_QL65_ML3_t.png",
                new ProductRating(3f, 400)),

            new Product(8, "Pierced Owl Rose Gold Plated Stainless Steel Double", 10.99f,
                "Rose Gold Plated Double Flared Tunnel Plug Earrings. Made of 316L Stainless Steel",
                "jewelery", "https://fakestoreapi.com/img/51UDEzMJVpL._AC_UL640_QL65_ML3_t.png",
                new ProductRating(1.9f, 100)),

            new Product(9, "WD 2TB Elements Portable External Hard Drive - USB 3.0 ", 64f,
                "USB 3.0 and USB 2.0 Compatibility Fast data transfers Improve PC Performance High Capacity",
                "electronics", "https://fakestoreapi.com/img/61IBBVJvSDL._AC_SY879_t.png",
                new ProductRating(3.3f, 203)),

            new Product(10, "SanDisk SSD PLUS 1TB Internal SSD - SATA III 6 Gb/s", 109f,
                "Easy upgrade for faster boot up, shutdown, application load and response",
                "electronics", "https://fakestoreapi.com/img/61U7T1koQqL._AC_SX679_t.png",
                new ProductRating(2.9f, 470)),

            new Product(11, "Silicon Power 256GB SSD 3D NAND A55 SLC Cache Performance Boost SATA III 2.5", 109f,
                "3D NAND flash are applied to deliver high transfer speeds",
                "electronics", "https://fakestoreapi.com/img/71kWymZ+c+L._AC_SX679_t.png",
                new ProductRating(4.8f, 319)),

            new Product(12, "WD 4TB Gaming Drive Works with Playstation 4 Portable External Hard Drive", 114f,
                "Expand your PS4 gaming experience, Play anywhere Fast and easy, setup",
                "electronics", "https://fakestoreapi.com/img/61mtL65D4cL._AC_SX679_t.png",
                new ProductRating(4.8f, 400)),

            new Product(13, "Acer SB220Q bi 21.5 inches Full HD (1920 x 1080) IPS Ultra-Thin", 599f,
                "21.5 inches Full HD (1920 x 1080) widescreen IPS display",
                "electronics", "https://fakestoreapi.com/img/81QpkIctqPL._AC_SX679_t.png",
                new ProductRating(2.9f, 250)),

            new Product(14, "Samsung 49-Inch CHG90 144Hz Curved Gaming Monitor (LC49HG90DMNXZA) – Super Ultrawide Screen QLED ", 999.99f,
                "49 INCH SUPER ULTRAWIDE 32:9 CURVED GAMING MONITOR",
                "electronics", "https://fakestoreapi.com/img/81Zt42ioCgL._AC_SX679_t.png",
                new ProductRating(2.2f, 140)),

            new Product(15, "BIYLACLESEN Women's 3-in-1 Snowboard Jacket Winter Coats", 56.99f,
                "Note:The Jackets is US standard size, Please choose size as your usual wear Material: 100% Polyester",
                "women's clothing", "https://fakestoreapi.com/img/51Y5NI-I5jL._AC_UX679_t.png",
                new ProductRating(2.6f, 235)),

            new Product(16, "Lock and Love Women's Removable Hooded Faux Leather Moto Biker Jacket", 29.95f,
                "100% POLYURETHANE(shell) 100% POLYESTER(lining) 75% POLYESTER 25% COTTON (SWEATER)",
                "women's clothing", "https://fakestoreapi.com/img/81XH0e8fefL._AC_UY879_t.png",
                new ProductRating(2.9f, 340)),

            new Product(17, "Rain Jacket Women Windbreaker Striped Climbing Raincoats", 39.99f,
                "Lightweight perfet for trip or casual wear---Long sleeve with hooded, adjustable drawstring waist design",
                "women's clothing", "https://fakestoreapi.com/img/71HblAHs5xL._AC_UY879_-2t.png",
                new ProductRating(3.8f, 679)),

            new Product(18, "MBJ Women's Solid Short Sleeve Boat Neck V ", 9.85f,
                "95% RAYON 5% SPANDEX, Made in USA or Imported",
                "women's clothing", "https://fakestoreapi.com/img/71z3kpMAYsL._AC_UY879_t.png",
                new ProductRating(4.7f, 130)),

            new Product(19, "Opna Women's Short Sleeve Moisture", 7.95f,
                "100% Polyester, Machine wash, 100% cationic polyester interlock",
                "women's clothing", "https://fakestoreapi.com/img/51eg55uWmdL._AC_UX679_t.png",
                new ProductRating(4.5f, 146)),
            new Product(20, "DANVOUY Womens T Shirt Casual Cotton Short", 12.99f,
                "95%Cotton,5%Spandex, Features: Casual, Short Sleeve, Letter Print,V-Neck,Fashion Tees",
                "women's clothing", "https://fakestoreapi.com/img/61pHAEJ4NML._AC_UX679_t.png",
                new ProductRating(3.6f, 145))
        );
    }
}
