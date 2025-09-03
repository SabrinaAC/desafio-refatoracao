package aula.solid;

// ----------------------------
// 1) LSP aplicado (formas geométricas corretas)
// ----------------------------
interface Shape {
    int getArea();
}

class Rectangle implements Shape {
    private final int width;
    private final int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

class Square implements Shape {
    private final int side;

    public Square(int side) {
        this.side = side;
    }

    @Override
    public int getArea() {
        return side * side;
    }
}

// ----------------------------
// 2) ISP aplicado (interfaces pequenas e  lógica)
// ----------------------------
interface Printer {
    void print(String content);
}

interface ScannerDevice {
    void scan(String document);
}

interface Fax {
    void fax(String number, String content);
}

// Impressora simples: só imprime
class BasicPrinter implements Printer {
    @Override
    public void print(String content) {
        System.out.println("[PRINT] " + content);
    }
}

// Multifuncional: imprime, escaneia e envia fax
class OfficeAllInOne implements Printer, ScannerDevice, Fax {
    @Override
    public void print(String content) {
        System.out.println("[PRINT] " + content);
    }

    @Override
    public void scan(String document) {
        System.out.println("[SCAN] " + document);
    }

    @Override
    public void fax(String number, String content) {
        System.out.println("[FAX] Enviando para " + number + ": " + content);
    }
}

// ----------------------------
// 3) Cliente ajustado
// ----------------------------
public class Main {
    public static void main(String[] args) {
        // ---------- LSP ----------
        Shape r1 = new Rectangle(5, 10);
        System.out.println("Área (retângulo): " + r1.getArea()); // 50

        Shape r2 = new Square(10);
        System.out.println("Área (quadrado): " + r2.getArea()); // 100

        // ---------- ISP ----------
        // Cliente que só precisa imprimir usa apenas Printer
        Printer simples = new BasicPrinter();
        simples.print("Contrato 123");

        // Cliente que precisa de mais recursos usa multifuncional
        OfficeAllInOne multi = new OfficeAllInOne();
        multi.print("Relatório 2024");
        multi.scan("RG");
        multi.fax("555-1234", "Olá");
    }
}
