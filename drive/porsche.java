import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class porsche here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class porsche extends Actor
{
    
    
    
    
    private int velocidadeObstaculo = 8; // Mantém o mesmo ritmo da pista e da Ferrari
    
    public porsche()
    {
        GreenfootImage imagem = getImage();
        // Redimensionando para caber na pista (tamanho similar ao que usamos antes)
        imagem.scale(170, 80); 
        setImage(imagem);
    }
    
    public void act()
    {
        // Anda para a esquerda
        setLocation(getX() - velocidadeObstaculo, getY());
        
        // Se chegar na borda esquerda, sai do jogo para não travar
        if (getX() <= 10 || isAtEdge()) {
            getWorld().removeObject(this);
        }
    }
    
}
