package Ex7;

public class Rectangle extends Forme{
	
	    private double longueur;
	    private double largeur;

	    public Rectangle(double longueur, double largeur)
	    {
	        this.longueur = longueur;
	        this.largeur = largeur;
	    }


	    public double calculerSurface() 
	    {
	        return longueur * largeur;
	    }

	    public double calculerPerimetre() 
	    {
	        return 2 * (longueur + largeur);
	    }
	    public boolean validerDimensions()
	    {
	        if( longueur > 0 && largeur > 0)
	        	return true ;
	        return false ;
	    }

	}

	
