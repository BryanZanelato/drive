import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class pressS here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class pressS extends Actor
{
    /**
     * Act - do whatever the pressS wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (Greenfoot.isKeyDown("s"))
        {
            Greenfoot.setWorld(new MyWorld());
        }
    }
    
    public pressS(){
        getImage().scale(350, 60);
    }
}
