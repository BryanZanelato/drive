import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class recomeçar here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class recomeçar extends World
{

    /**
     * Constructor for objects of class recomeçar.
     * 
     */
    public recomeçar()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1);
        addObject(new pressW(), 300, 200);
    }
}
