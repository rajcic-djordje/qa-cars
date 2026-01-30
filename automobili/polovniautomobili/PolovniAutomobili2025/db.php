<?php


class Db
{
    const host = "localhost"; // podesiti ogvarajucu putanju i port
    const dbname = "cars";
    const user = "root";
    const pass = "";
    
    private $dbh;
    
    function __construct() 
    {
        try
        {
            $string = "mysql:host=".self::host.";dbname=".self::dbname;
            $this->dbh = new PDO($string, self::user, self::pass);
        } catch (Exception $ex) 
        {
            echo "greska prilikom konekcije sa bazom!";
            die();
        }
    }
    function __destruct() 
    {
        $this->dbh = null;
    }
    function proveriKorisnika($user, $pass)
    {
        $pass = sha1($pass);
        $sql = "select * from korisnik where username = '$user' and password = '$pass'";
        $upit = $this->dbh->query($sql);
        return $upit->fetch(PDO::FETCH_ASSOC);
    }



    public function IzdvojeniAutomobili()
    {
        $sql = "SELECT * FROM automobil a JOIN proizvodjac p ON a.proizvodjac_id = p.id JOIN tip t ON a.tip_id = t.id WHERE a.izdvojen = 1";
        $upit = $this->dbh->query($sql);
        $automobili = $upit->fetchAll(PDO::FETCH_ASSOC);
        return $automobili;
    }

    public function SpisakAutomobila($model, $proizvodjac, $tip, $cena_do, $godina_od)
    {

        $sql = "SELECT * FROM automobil a JOIN proizvodjac p ON a.proizvodjac_id = p.id JOIN tip t ON a.tip_id = t.id WHERE 1";
        if ($model != "")
        {
            $sql = $sql." AND a.model LIKE '%".$model."%'";
            // var_dump($sql);
        }
        if ($proizvodjac != "")
        {
            $sql = $sql." AND p.proizvodjac LIKE '%".$proizvodjac."%'";
        }
        
        if ($tip != "") 
        {
            $sql = $sql." AND t.karoserija LIKE '".$tip."'";
        }
        if ($cena_do != 0) 
        {
            $sql = $sql." AND a.cena <= ".$cena_do;
        }
        if ($godina_od != 0)
        {
            $sql = $sql." AND a.godina_proizvodnje >= ".$godina_od;
        }
        
        $upit = $this->dbh->query($sql);
        $automobili = $upit->fetchAll(PDO::FETCH_ASSOC);
        
        return $automobili;
    }

    public function Proizvodjaci()
    {
        $sql = "SELECT * FROM proizvodjac";
        $upit = $this->dbh->query($sql);
        $proizvodjaci = $upit->fetchAll(PDO::FETCH_ASSOC);
        return $proizvodjaci;
        
    }

    public function TipoviKaroserije(){
        $sql = "SELECT * FROM tip";
        $upit = $this->dbh->query($sql);
        $tipovi = $upit->fetchAll(PDO::FETCH_ASSOC);
        return $tipovi;
    }

    public function AutomobilById($idAutomobila)
    {
        $sql = "SELECT * FROM automobil a JOIN proizvodjac p ON a.proizvodjac_id = p.id JOIN tip t ON a.tip_id = t.id WHERE a.automobil_id = ".$idAutomobila;
        $upit = $this->dbh->query($sql);
        return $upit->fetch(PDO::FETCH_ASSOC);
    }

    // dodati sort po ceni



}

?>