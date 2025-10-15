package com.etl.main;

import com.etl.extract.APIExtractor;
import com.etl.extract.ProductAPIExtractor;
import com.etl.transform.DataTransformer;
import com.etl.load.DatabaseLoader;
import com.etl.load.ProductDAO;
import com.etl.model.UserRecord;
import com.etl.model.Product;
import com.etl.util.TablePrinter;

import java.util.List;
import java.util.logging.Logger;

public class ETLApp {
    private static final Logger logger = Logger.getLogger(ETLApp.class.getName());

    public static void main(String[] args) {
        try {
            // ----------------- User ETL -----------------
            logger.info("Extracting user data from API...");
            APIExtractor extractor = new APIExtractor();
            List<UserRecord> rawData = extractor.extract();

            logger.info("Transforming user data...");
            DataTransformer transformer = new DataTransformer();
            List<UserRecord> transformedData = transformer.transform(rawData);

            logger.info("Loading users into SQL Server...");
            DatabaseLoader loader = new DatabaseLoader();
            loader.load(transformedData);

            logger.info("Reading users from database...");
            TablePrinter.printUsers(transformedData);

            // ----------------- Product CRUD -----------------
            logger.info("Extracting product data from API...");
            ProductAPIExtractor productExtractor = new ProductAPIExtractor();
            List<Product> products = productExtractor.extract();

            ProductDAO productDAO = new ProductDAO();
            logger.info("Merging products into database...");
            for (Product p : products) {
                productDAO.merge(p);
            }

            logger.info("Reading all products from database...");
            TablePrinter.printProducts(productDAO.getAll());

           

            logger.info("Deleting productId=2...");
            productDAO.delete(2);

            logger.info("Final state of Products table:");
            TablePrinter.printProducts(productDAO.getAll());

            logger.info("ETL + CRUD operations completed!");

        } catch (Exception e) {
            logger.severe("ETL/CRUD process failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
