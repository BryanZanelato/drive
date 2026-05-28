import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ferrari here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ferrari extends Actor
{
    private int velocidadeObstaculo = 8;
    
    public ferrari()
    {
        GreenfootImage imagem = getImage();
        // Mudamos de (120, 50) para (96, 40) para encolher o carro um pouco
        imagem.scale(170, 85); 
        setImage(imagem);
    }
    
    
    /**
     * Act - do whatever the ferrari wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
      
         
        // Move o obstáculo para a esquerda
        setLocation(getX() - velocidadeObstaculo, getY());
        
        // Se o carro sair completamente pelo lado esquerdo da tela (X < 0)
        // Se chegar no final do cenário, remove o objeto para não travar
        if (getX() <= 10 || isAtEdge()) {
            getWorld().removeObject(this);
        }
        // Add your action code here.
    }
}
