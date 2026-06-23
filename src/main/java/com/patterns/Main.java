package com.patterns;

import com.patterns.singleton.ConnectionPool;
import com.patterns.singleton.MetricsRegistry;

import com.patterns.strategy.promotion.*;
import com.patterns.strategy.enemy.*;
import com.patterns.strategy.logistics.*;

import com.patterns.adapter.tax.*;
import com.patterns.adapter.graphics.*;

import com.patterns.abstractfactory.cloud.*;
import com.patterns.abstractfactory.gui.*;

import com.patterns.factorymethod.document.*;

public class Main {

    public static void main(String[] args) {
        section("0. SINGLETON - Pool de conexiones y registro de metricas");
        ConnectionPool pool = ConnectionPool.getInstance();
        System.out.println(pool.getConnection());
        System.out.println(pool.getConnection());
        System.out.println("Misma instancia? " + (pool == ConnectionPool.getInstance()));

        MetricsRegistry metrics = MetricsRegistry.getInstance();
        metrics.increment("checkouts");
        metrics.increment("checkouts");
        metrics.recordTime("checkout_ms", 120);
        metrics.printReport();

        section("1. STRATEGY - Promociones de tienda");
        Checkout checkout = new Checkout(new NoPromotion());
        checkout.calculateFinalPrice(100.0);
        checkout.setPromotion(new BlackFridayPromotion());
        checkout.calculateFinalPrice(100.0);
        checkout.setPromotion(new TwoForOnePromotion());
        checkout.calculateFinalPrice(100.0);

        section("2. ADAPTER - Validacion tributaria del gobierno");
        TaxValidator validator = new GovTaxAdapter(new GovernmentTaxService());
        boolean valido = validator.validateInvoice("FAC-001", 45.50);
        System.out.println("Factura valida? " + valido);

        section("3. ABSTRACT FACTORY - Despliegue en AWS o Azure");
        deployWith(new AWSFactory());
        deployWith(new AzureFactory());

        section("4. FACTORY METHOD - Editor de documentos");
        DocumentCreator letterCreator = new LetterCreator();
        letterCreator.createNewDocument();
        DocumentCreator invoiceCreator = new InvoiceCreator();
        invoiceCreator.createNewDocument();
        DocumentCreator resumeCreator = new ResumeCreator();
        resumeCreator.createNewDocument();

        section("5. STRATEGY - Comportamiento de enemigos (cambia en runtime)");
        Enemy boss = new Enemy("Jefe final", new DefensiveBehavior());
        boss.performTurn();
        boss.setBehavior(new AggressiveBehavior());
        boss.performTurn();
        boss.setBehavior(new RandomBehavior());
        boss.performTurn();

        section("6. (Singleton ya mostrado arriba) Metricas finales");
        metrics.printReport();

        section("7. ADAPTER - Libreria grafica vieja con render()");
        LegacyGraphicsLibrary legacy = new LegacyGraphicsLibrary();
        Renderable line = new GraphicsAdapter(legacy, GraphicsAdapter.Shape.LINE);
        Renderable circle = new GraphicsAdapter(legacy, GraphicsAdapter.Shape.CIRCLE);
        line.render();
        circle.render();

        section("8. STRATEGY - Transportista de logistica segun ruta");
        LogisticsPlanner planner = new LogisticsPlanner(new RoadTransport());
        planner.planShipment("Cuenca -> Quito");
        planner.setTransport(new SeaTransport());
        planner.planShipment("Guayaquil -> Shanghai");
        planner.setTransport(new AirTransport());
        planner.planShipment("Quito -> Madrid");

        section("9. ABSTRACT FACTORY - UI nativa multiplataforma");
        renderUI(new WindowsFactory());
        renderUI(new MacFactory());
        renderUI(new LinuxFactory());
    }

    private static void deployWith(CloudProviderFactory factory) {
        Storage storage = factory.createStorage();
        MessageQueue queue = factory.createQueue();
        Database db = factory.createDatabase();

        storage.save("reporte.pdf");
        queue.publish("nuevo-pedido");
        db.query("SELECT * FROM ordenes");
    }

    private static void renderUI(GUIFactory factory) {
        factory.createButton().render();
        factory.createCheckbox().render();
        factory.createMenu().render();
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
    }
}
