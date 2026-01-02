package inventory;

public class Product {
    private Integer productid;
    private String releaseDate;
    private String name;
    private String platform;
    private Double price;
    public Integer stock;


    public Product(Integer productid,String releaseDate, String name, String platform,  Double price, Integer stock) {
        this.productid = productid;
        this.releaseDate = releaseDate;
        this.name = name;
        this.platform = platform;
        this.price = price;
        this.stock = stock;
    }

    public Integer getProductid() {
        return productid;
    }
    
    public String getReleaseDate() {
    	return releaseDate;
    }

    public String getName() {
        return name;
    }
    
    public String getPlatform() {
        return platform;
    }

    public Double getPrice() {
        return price;
    }
   
    public void setName(String name) {
        this.name = name;
    }
    
    public Integer getStock() {
    	return stock;
    }
  
       public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }
    
    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
    
    public void setStock(Integer stock) {
    	this.stock = stock;
    }

    public String toString() {
        return productid + " | " + releaseDate + " | " + name + " | " + platform + " | £ " + String.format("%.2f", price);
    }
}

