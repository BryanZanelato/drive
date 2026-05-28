import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class bmw here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class bmw extends Actor
{
    /**
     * Act - do whatever the bmw wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public bmw()
    {
        GreenfootImage imagem = getImage();
        // Mudamos de (120, 50) para (96, 40) para encolher o carro um pouco
        imagem.scale(190, 90); 
        setImage(imagem);
    }
    
    
    
    
    
    public void act()
    {
        
if(Greenfoot.isKeyDown("up"))
    {
        setLocation(getX(), getY() - 5);
    }

    if(Greenfoot.isKeyDown("down"))
    {
        setLocation(getX(), getY() + 5);
    }  
    
    checarColisao();
    
        // Add your action code here.
    }
    
    
    
     private void checarColisao()
    {
        // O jogo para se tocar na Ferrari OU (||) se tocar na m3gts
    if (isTouching(ferrari.class) || isTouching(porsche.class)) {
        Greenfoot.playSound("batida.mp3");
        Greenfoot.setWorld(new recomeçar());
        
    }
    
    
    
       
        // Add your action code here.
    }
    
    
    
    
}
