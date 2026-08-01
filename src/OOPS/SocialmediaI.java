package OOPS;

interface SocialMediaI {
    void Messages();
    void Share();
    void comments();
    void profile();
    void friends();
    void calls();
    void influencers();
    void vlogs();
    void followers();
    void videos();
    void posts();
    void twit();
}

interface Instagram{
    void posts();
    void followers();
    void videos();
    void Share();
    void comments();
    void influencers();
}

interface Twitter{
    void twit();
    void posts();
    void comments();
    void Share();
}

interface Thread{
    void posts();
    void comments();
    void video();
}

interface Facebook{
    void video();
    void call();
    void story();
}

public class SocialmediaI implements Instagram,Twitter,Thread,Facebook{
    @Override
    public void posts(){
        System.out.println("Posted Successfully");
    }
    @Override
    public void followers(){
        System.out.println("1K");
    }
    @Override
    public void videos(){
        System.out.println("Video posted successfully");
    }
    @Override
    public void Share(){
        System.out.println("Shared to @user1234");
    }
    @Override
    public void comments(){
        System.out.println("147 comments");
    }

    @Override
    public void video() {
        System.out.println("Video posted successfully");
    }

    @Override
    public void influencers(){
        System.out.println("1M+");
    }

    @Override
    public void twit(){
        System.out.println("Twitted successfully");
    }

    @Override
    public void call() {
        System.out.println("Call declined");
    }

    @Override
    public void story() {
        System.out.println("story posted");
    }
}

class main{
    static void main() {
        Instagram insta = new SocialmediaI();
        Twitter t = new SocialmediaI();
        Thread Th = new SocialmediaI();
        Facebook F = new SocialmediaI();
        insta.comments();
        insta.influencers();
        t.Share();
        Th.video();
        F.call();
    }
}


