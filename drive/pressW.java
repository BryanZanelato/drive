import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class pressW here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class pressW extends Actor
{
    /**
     * Act - do whatever the pressW wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (Greenfoot.isKeyDown("w"))
        {
            Greenfoot.setWorld(new Intro());
        }
    }
    
    public pressW(){
        getImage().scale(350, 60);
    }
}
