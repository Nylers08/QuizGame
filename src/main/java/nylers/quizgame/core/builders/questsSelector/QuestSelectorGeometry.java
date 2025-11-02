package nylers.quizgame.core.builders.questsSelector;

import nylers.quizgame.core.point.Point;

public class QuestSelectorGeometry {

    public int screenWidth = 1280;
    public int indentSides = 20;
    public int indentEnds = 80;
    public double modForVisualDist = 0.5;
    public int btnInWidth = 10;

    public double btnRadius;
    public double realDist;

    public Point startPos;
    public Point currentPos;


    public QuestSelectorGeometry(){
        init();
    }

    public QuestSelectorGeometry(int screenWidth, int indentSides, int indentEnds, double modForVisualDist, int btnInWidth){
        this.screenWidth = screenWidth;
        this.indentSides = indentSides;
        this.indentEnds = indentEnds;
        this.modForVisualDist = modForVisualDist;
        this.btnInWidth = btnInWidth;

        init();
    }

    private void init(){
        double workWidth = screenWidth - (indentSides*2);
        this.realDist = workWidth/btnInWidth;
        this.btnRadius = realDist / (modForVisualDist +1);

        this.startPos = new Point(indentSides, indentEnds);
        this.currentPos = new Point(startPos.x, startPos.y);
    }

    public void moveCurrentPos(int currentQuest){
        if(currentQuest % btnInWidth == 0){
            currentPos.x = startPos.x;;
            currentPos.y += realDist;
        } else {
            currentPos.x += realDist;
        }
    }

    public void resetCurrentPos(){
        currentPos.x = startPos.x;
        currentPos.y = startPos.y;
    }
}
