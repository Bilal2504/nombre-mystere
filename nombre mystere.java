int myst,coups=11,saisie=0,essai=1;
String user1,user2; 

user1 = Saisie.lire_String("Le joueur 1 saisi son prénom");
user2 = Saisie.lire_String("Le joueur 2 saisi son prénom");

myst = Saisie.lire_int(user1+" , saisissez un nombre mystère entre 0 et 100");		
		
while  (myst<0 || myst>100) 
{	
System.out.println("Erreur syntaxe, réessayez");
myst = Saisie.lire_int("Saisir un nombre mystère entre 0 et 100");
}		
System.out.println("Le nombre mystère a été décidé par "+user1);


while (saisie != myst && essai <coups) {
saisie = Saisie.lire_int(user2+" , devinez le nombre de "+user1+" compris entre 0 et 100");
	
if (saisie == myst) 
{ System.out.println("Vous avez gagné !");  
if (essai == 1) 
{System.out.println(essai+" coup a été nécessaire pour trouver le nombre de "+user1);}
else 
{System.out.println(essai+" coups ont été nécessaires pour trouver le nombre de "+user1);}
}
else if (saisie < myst)  
{ System.out.println("Le nombre est trop petit !"); }  
else   
{ System.out.println("Le nombre est trop grand !"); }
essai = essai+1;  

if (essai == coups) 
{ System.out.println("Le nombre de coups est épuisé, vous avez perdu !"); }

}

	}  
}	