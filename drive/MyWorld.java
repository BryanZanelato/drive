import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

  // Variável para controlar a posição X do fundo
    private int posicaoFundo = 0;
    // Velocidade com que a pista se move (mude o número para correr mais ou menos)
    private int velocidadePista = 8; 
    // Guarda a imagem da pista
    private GreenfootImage imagemPista;  
    // Variável para contar o tempo entre o surgimento de cada obstáculo
    private int temporizadorSpawn = 0;
    
    public MyWorld()
    {     
        // Cria o mundo com 1250x600 pixels
        super(1250, 600, 1); 
        
        // Carrega uma cópia limpa da imagem atual do fundo do seu mundo
        imagemPista = new GreenfootImage(getBackground());
        
        // Adiciona o seu carro na pista
        bmw bmwM3 = new bmw();
        addObject(bmwM3, 140, 215); // Ajustado para a faixa de cima
       
    }

    public void act()
    {
        moverPista();
        gerarObstaculos();
        contadorTempo++; 
    
    
    if (contadorTempo % 60 == 0) {
        segundos++;
    }
    
    
    showText("Tempo: " + segundos  , 100, 30);

    }

    private void moverPista()
    {
        // Subtrai a velocidade para a pista ir da direita para a esquerda
        posicaoFundo = posicaoFundo - velocidadePista;
        
        // Como o mundo agora tem 1250, o reset deve acontecer em -1250
        if (posicaoFundo <= -1250) {
            posicaoFundo = 0;
        }
        
        // 1. Limpa o fundo atual do mundo
        getBackground().clear();
        
        
        // 2. Desenha as duas cópias da pista ajustadas para a largura de 1250
        getBackground().drawImage(imagemPista, posicaoFundo, 0);
        getBackground().drawImage(imagemPista, posicaoFundo + 1250, 0);
    }
    
    
    
    
    
    private void gerarObstaculos()
    {
        temporizadorSpawn++;
    
    if (temporizadorSpawn >= 100) {
        // Criamos uma variável genérica do tipo Actor para guardar o carro sorteado
        Actor novoObstaculo;
        
        // Sorteia um número: 0 ou 1
        int tipoCarro = Greenfoot.getRandomNumber(2);
        
        if (tipoCarro == 0) {
            novoObstaculo = new ferrari();
        } else {
            novoObstaculo = new porsche(); // Cria a sua nova BMW M3 GTS
        }
        
        // Sorteia se o carro vem na faixa de cima ou de baixo
        int[] faixasY = {215, 430}; 
        int yAleatorio = faixasY[Greenfoot.getRandomNumber(faixasY.length)];
        
        // Coloca o obstáculo sorteado na pista
        addObject(novoObstaculo, 1350, yAleatorio);
        
        temporizadorSpawn = 0; // Reseta o tempo para o próximo spawn
    }
    }
    private int contadorTempo = 0;
    private int segundos = 0;

    
    
    
    
        
}

