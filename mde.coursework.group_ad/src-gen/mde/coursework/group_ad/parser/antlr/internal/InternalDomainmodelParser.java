package mde.coursework.group_ad.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import mde.coursework.group_ad.services.DomainmodelGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalDomainmodelParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'('", "')'", "'x'", "'='", "'y'", "'z'", "'create map'", "'x ='", "'y ='", "'z ='", "'create payload'", "'weight ='", "'size ='", "'create drone'", "'speed ='", "'lift ='", "'energy ='", "'start ='", "'end ='", "'payload ='", "'move'", "'up'", "'down'", "'left'", "'right'", "'forward'", "'backward'", "'2D'", "'3D'", "'Manual'", "'Automatic'", "'config'", "'dimension'", "'interaction'", "'create obstacle'", "'from'", "'create environment'", "'map ='", "'obstacles ='", "'['", "']'", "'drones ='", "'add'", "'to'", "'remove'", "'set'", "'start'", "'x='", "'y='", "'z='", "'end'", "'create maneuver'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__59=59;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__55=55;
    public static final int T__12=12;
    public static final int T__56=56;
    public static final int T__13=13;
    public static final int T__57=57;
    public static final int T__14=14;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=5;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=4;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__62=62;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

    // delegates
    // delegators


        public InternalDomainmodelParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalDomainmodelParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalDomainmodelParser.tokenNames; }
    public String getGrammarFileName() { return "InternalDomainmodel.g"; }



     	private DomainmodelGrammarAccess grammarAccess;

        public InternalDomainmodelParser(TokenStream input, DomainmodelGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "DomainModel";
       	}

       	@Override
       	protected DomainmodelGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleDomainModel"
    // InternalDomainmodel.g:64:1: entryRuleDomainModel returns [EObject current=null] : iv_ruleDomainModel= ruleDomainModel EOF ;
    public final EObject entryRuleDomainModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDomainModel = null;


        try {
            // InternalDomainmodel.g:64:52: (iv_ruleDomainModel= ruleDomainModel EOF )
            // InternalDomainmodel.g:65:2: iv_ruleDomainModel= ruleDomainModel EOF
            {
             newCompositeNode(grammarAccess.getDomainModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDomainModel=ruleDomainModel();

            state._fsp--;

             current =iv_ruleDomainModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDomainModel"


    // $ANTLR start "ruleDomainModel"
    // InternalDomainmodel.g:71:1: ruleDomainModel returns [EObject current=null] : ( (lv_elements_0_0= ruleElement ) )* ;
    public final EObject ruleDomainModel() throws RecognitionException {
        EObject current = null;

        EObject lv_elements_0_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:77:2: ( ( (lv_elements_0_0= ruleElement ) )* )
            // InternalDomainmodel.g:78:2: ( (lv_elements_0_0= ruleElement ) )*
            {
            // InternalDomainmodel.g:78:2: ( (lv_elements_0_0= ruleElement ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==17||LA1_0==21||LA1_0==24||LA1_0==31||LA1_0==42||LA1_0==45||LA1_0==47||LA1_0==53||(LA1_0>=55 && LA1_0<=56)||LA1_0==62) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalDomainmodel.g:79:3: (lv_elements_0_0= ruleElement )
            	    {
            	    // InternalDomainmodel.g:79:3: (lv_elements_0_0= ruleElement )
            	    // InternalDomainmodel.g:80:4: lv_elements_0_0= ruleElement
            	    {

            	    				newCompositeNode(grammarAccess.getDomainModelAccess().getElementsElementParserRuleCall_0());
            	    			
            	    pushFollow(FOLLOW_3);
            	    lv_elements_0_0=ruleElement();

            	    state._fsp--;


            	    				if (current==null) {
            	    					current = createModelElementForParent(grammarAccess.getDomainModelRule());
            	    				}
            	    				add(
            	    					current,
            	    					"elements",
            	    					lv_elements_0_0,
            	    					"mde.coursework.group_ad.Domainmodel.Element");
            	    				afterParserOrEnumRuleCall();
            	    			

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDomainModel"


    // $ANTLR start "entryRuleElement"
    // InternalDomainmodel.g:100:1: entryRuleElement returns [EObject current=null] : iv_ruleElement= ruleElement EOF ;
    public final EObject entryRuleElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleElement = null;


        try {
            // InternalDomainmodel.g:100:48: (iv_ruleElement= ruleElement EOF )
            // InternalDomainmodel.g:101:2: iv_ruleElement= ruleElement EOF
            {
             newCompositeNode(grammarAccess.getElementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleElement=ruleElement();

            state._fsp--;

             current =iv_ruleElement; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleElement"


    // $ANTLR start "ruleElement"
    // InternalDomainmodel.g:107:1: ruleElement returns [EObject current=null] : (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd | this_CreatePayload_8= ruleCreatePayload | this_MoveCommand_9= ruleMoveCommand | this_CreateManeuver_10= ruleCreateManeuver | this_ConfigCommand_11= ruleConfigCommand ) ;
    public final EObject ruleElement() throws RecognitionException {
        EObject current = null;

        EObject this_CreateMap_0 = null;

        EObject this_CreateDrone_1 = null;

        EObject this_CreateObstacle_2 = null;

        EObject this_CreateEnvironment_3 = null;

        EObject this_AddToEnvironment_4 = null;

        EObject this_RemoveFromEnvironment_5 = null;

        EObject this_SetDroneStart_6 = null;

        EObject this_SetDroneEnd_7 = null;

        EObject this_CreatePayload_8 = null;

        EObject this_MoveCommand_9 = null;

        EObject this_CreateManeuver_10 = null;

        EObject this_ConfigCommand_11 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:113:2: ( (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd | this_CreatePayload_8= ruleCreatePayload | this_MoveCommand_9= ruleMoveCommand | this_CreateManeuver_10= ruleCreateManeuver | this_ConfigCommand_11= ruleConfigCommand ) )
            // InternalDomainmodel.g:114:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd | this_CreatePayload_8= ruleCreatePayload | this_MoveCommand_9= ruleMoveCommand | this_CreateManeuver_10= ruleCreateManeuver | this_ConfigCommand_11= ruleConfigCommand )
            {
            // InternalDomainmodel.g:114:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd | this_CreatePayload_8= ruleCreatePayload | this_MoveCommand_9= ruleMoveCommand | this_CreateManeuver_10= ruleCreateManeuver | this_ConfigCommand_11= ruleConfigCommand )
            int alt2=12;
            alt2 = dfa2.predict(input);
            switch (alt2) {
                case 1 :
                    // InternalDomainmodel.g:115:3: this_CreateMap_0= ruleCreateMap
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCreateMapParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_CreateMap_0=ruleCreateMap();

                    state._fsp--;


                    			current = this_CreateMap_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:124:3: this_CreateDrone_1= ruleCreateDrone
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCreateDroneParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_CreateDrone_1=ruleCreateDrone();

                    state._fsp--;


                    			current = this_CreateDrone_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalDomainmodel.g:133:3: this_CreateObstacle_2= ruleCreateObstacle
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCreateObstacleParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_CreateObstacle_2=ruleCreateObstacle();

                    state._fsp--;


                    			current = this_CreateObstacle_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalDomainmodel.g:142:3: this_CreateEnvironment_3= ruleCreateEnvironment
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCreateEnvironmentParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_CreateEnvironment_3=ruleCreateEnvironment();

                    state._fsp--;


                    			current = this_CreateEnvironment_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalDomainmodel.g:151:3: this_AddToEnvironment_4= ruleAddToEnvironment
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getAddToEnvironmentParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_AddToEnvironment_4=ruleAddToEnvironment();

                    state._fsp--;


                    			current = this_AddToEnvironment_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalDomainmodel.g:160:3: this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getRemoveFromEnvironmentParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_RemoveFromEnvironment_5=ruleRemoveFromEnvironment();

                    state._fsp--;


                    			current = this_RemoveFromEnvironment_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 7 :
                    // InternalDomainmodel.g:169:3: this_SetDroneStart_6= ruleSetDroneStart
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getSetDroneStartParserRuleCall_6());
                    		
                    pushFollow(FOLLOW_2);
                    this_SetDroneStart_6=ruleSetDroneStart();

                    state._fsp--;


                    			current = this_SetDroneStart_6;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 8 :
                    // InternalDomainmodel.g:178:3: this_SetDroneEnd_7= ruleSetDroneEnd
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getSetDroneEndParserRuleCall_7());
                    		
                    pushFollow(FOLLOW_2);
                    this_SetDroneEnd_7=ruleSetDroneEnd();

                    state._fsp--;


                    			current = this_SetDroneEnd_7;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 9 :
                    // InternalDomainmodel.g:187:3: this_CreatePayload_8= ruleCreatePayload
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCreatePayloadParserRuleCall_8());
                    		
                    pushFollow(FOLLOW_2);
                    this_CreatePayload_8=ruleCreatePayload();

                    state._fsp--;


                    			current = this_CreatePayload_8;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 10 :
                    // InternalDomainmodel.g:196:3: this_MoveCommand_9= ruleMoveCommand
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getMoveCommandParserRuleCall_9());
                    		
                    pushFollow(FOLLOW_2);
                    this_MoveCommand_9=ruleMoveCommand();

                    state._fsp--;


                    			current = this_MoveCommand_9;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 11 :
                    // InternalDomainmodel.g:205:3: this_CreateManeuver_10= ruleCreateManeuver
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCreateManeuverParserRuleCall_10());
                    		
                    pushFollow(FOLLOW_2);
                    this_CreateManeuver_10=ruleCreateManeuver();

                    state._fsp--;


                    			current = this_CreateManeuver_10;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 12 :
                    // InternalDomainmodel.g:214:3: this_ConfigCommand_11= ruleConfigCommand
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getConfigCommandParserRuleCall_11());
                    		
                    pushFollow(FOLLOW_2);
                    this_ConfigCommand_11=ruleConfigCommand();

                    state._fsp--;


                    			current = this_ConfigCommand_11;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleElement"


    // $ANTLR start "entryRuleCoordinates"
    // InternalDomainmodel.g:226:1: entryRuleCoordinates returns [EObject current=null] : iv_ruleCoordinates= ruleCoordinates EOF ;
    public final EObject entryRuleCoordinates() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCoordinates = null;


        try {
            // InternalDomainmodel.g:226:52: (iv_ruleCoordinates= ruleCoordinates EOF )
            // InternalDomainmodel.g:227:2: iv_ruleCoordinates= ruleCoordinates EOF
            {
             newCompositeNode(grammarAccess.getCoordinatesRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCoordinates=ruleCoordinates();

            state._fsp--;

             current =iv_ruleCoordinates; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCoordinates"


    // $ANTLR start "ruleCoordinates"
    // InternalDomainmodel.g:233:1: ruleCoordinates returns [EObject current=null] : (otherlv_0= '(' ( ( (lv_explicit_1_0= ruleExplicitCoordinates ) ) | ( (lv_simple_2_0= ruleSimpleCoordinates ) ) ) otherlv_3= ')' ) ;
    public final EObject ruleCoordinates() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_3=null;
        EObject lv_explicit_1_0 = null;

        EObject lv_simple_2_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:239:2: ( (otherlv_0= '(' ( ( (lv_explicit_1_0= ruleExplicitCoordinates ) ) | ( (lv_simple_2_0= ruleSimpleCoordinates ) ) ) otherlv_3= ')' ) )
            // InternalDomainmodel.g:240:2: (otherlv_0= '(' ( ( (lv_explicit_1_0= ruleExplicitCoordinates ) ) | ( (lv_simple_2_0= ruleSimpleCoordinates ) ) ) otherlv_3= ')' )
            {
            // InternalDomainmodel.g:240:2: (otherlv_0= '(' ( ( (lv_explicit_1_0= ruleExplicitCoordinates ) ) | ( (lv_simple_2_0= ruleSimpleCoordinates ) ) ) otherlv_3= ')' )
            // InternalDomainmodel.g:241:3: otherlv_0= '(' ( ( (lv_explicit_1_0= ruleExplicitCoordinates ) ) | ( (lv_simple_2_0= ruleSimpleCoordinates ) ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCoordinatesAccess().getLeftParenthesisKeyword_0());
            		
            // InternalDomainmodel.g:245:3: ( ( (lv_explicit_1_0= ruleExplicitCoordinates ) ) | ( (lv_simple_2_0= ruleSimpleCoordinates ) ) )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==13) ) {
                alt3=1;
            }
            else if ( (LA3_0==RULE_INT) ) {
                alt3=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalDomainmodel.g:246:4: ( (lv_explicit_1_0= ruleExplicitCoordinates ) )
                    {
                    // InternalDomainmodel.g:246:4: ( (lv_explicit_1_0= ruleExplicitCoordinates ) )
                    // InternalDomainmodel.g:247:5: (lv_explicit_1_0= ruleExplicitCoordinates )
                    {
                    // InternalDomainmodel.g:247:5: (lv_explicit_1_0= ruleExplicitCoordinates )
                    // InternalDomainmodel.g:248:6: lv_explicit_1_0= ruleExplicitCoordinates
                    {

                    						newCompositeNode(grammarAccess.getCoordinatesAccess().getExplicitExplicitCoordinatesParserRuleCall_1_0_0());
                    					
                    pushFollow(FOLLOW_5);
                    lv_explicit_1_0=ruleExplicitCoordinates();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getCoordinatesRule());
                    						}
                    						set(
                    							current,
                    							"explicit",
                    							lv_explicit_1_0,
                    							"mde.coursework.group_ad.Domainmodel.ExplicitCoordinates");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:266:4: ( (lv_simple_2_0= ruleSimpleCoordinates ) )
                    {
                    // InternalDomainmodel.g:266:4: ( (lv_simple_2_0= ruleSimpleCoordinates ) )
                    // InternalDomainmodel.g:267:5: (lv_simple_2_0= ruleSimpleCoordinates )
                    {
                    // InternalDomainmodel.g:267:5: (lv_simple_2_0= ruleSimpleCoordinates )
                    // InternalDomainmodel.g:268:6: lv_simple_2_0= ruleSimpleCoordinates
                    {

                    						newCompositeNode(grammarAccess.getCoordinatesAccess().getSimpleSimpleCoordinatesParserRuleCall_1_1_0());
                    					
                    pushFollow(FOLLOW_5);
                    lv_simple_2_0=ruleSimpleCoordinates();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getCoordinatesRule());
                    						}
                    						set(
                    							current,
                    							"simple",
                    							lv_simple_2_0,
                    							"mde.coursework.group_ad.Domainmodel.SimpleCoordinates");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_3=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getCoordinatesAccess().getRightParenthesisKeyword_2());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCoordinates"


    // $ANTLR start "entryRuleExplicitCoordinates"
    // InternalDomainmodel.g:294:1: entryRuleExplicitCoordinates returns [EObject current=null] : iv_ruleExplicitCoordinates= ruleExplicitCoordinates EOF ;
    public final EObject entryRuleExplicitCoordinates() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExplicitCoordinates = null;


        try {
            // InternalDomainmodel.g:294:60: (iv_ruleExplicitCoordinates= ruleExplicitCoordinates EOF )
            // InternalDomainmodel.g:295:2: iv_ruleExplicitCoordinates= ruleExplicitCoordinates EOF
            {
             newCompositeNode(grammarAccess.getExplicitCoordinatesRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleExplicitCoordinates=ruleExplicitCoordinates();

            state._fsp--;

             current =iv_ruleExplicitCoordinates; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExplicitCoordinates"


    // $ANTLR start "ruleExplicitCoordinates"
    // InternalDomainmodel.g:301:1: ruleExplicitCoordinates returns [EObject current=null] : (otherlv_0= 'x' otherlv_1= '=' ( (lv_x_2_0= RULE_INT ) ) otherlv_3= 'y' otherlv_4= '=' ( (lv_y_5_0= RULE_INT ) ) (otherlv_6= 'z' otherlv_7= '=' ( (lv_z_8_0= RULE_INT ) ) )? ) ;
    public final EObject ruleExplicitCoordinates() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_x_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_y_5_0=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token lv_z_8_0=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:307:2: ( (otherlv_0= 'x' otherlv_1= '=' ( (lv_x_2_0= RULE_INT ) ) otherlv_3= 'y' otherlv_4= '=' ( (lv_y_5_0= RULE_INT ) ) (otherlv_6= 'z' otherlv_7= '=' ( (lv_z_8_0= RULE_INT ) ) )? ) )
            // InternalDomainmodel.g:308:2: (otherlv_0= 'x' otherlv_1= '=' ( (lv_x_2_0= RULE_INT ) ) otherlv_3= 'y' otherlv_4= '=' ( (lv_y_5_0= RULE_INT ) ) (otherlv_6= 'z' otherlv_7= '=' ( (lv_z_8_0= RULE_INT ) ) )? )
            {
            // InternalDomainmodel.g:308:2: (otherlv_0= 'x' otherlv_1= '=' ( (lv_x_2_0= RULE_INT ) ) otherlv_3= 'y' otherlv_4= '=' ( (lv_y_5_0= RULE_INT ) ) (otherlv_6= 'z' otherlv_7= '=' ( (lv_z_8_0= RULE_INT ) ) )? )
            // InternalDomainmodel.g:309:3: otherlv_0= 'x' otherlv_1= '=' ( (lv_x_2_0= RULE_INT ) ) otherlv_3= 'y' otherlv_4= '=' ( (lv_y_5_0= RULE_INT ) ) (otherlv_6= 'z' otherlv_7= '=' ( (lv_z_8_0= RULE_INT ) ) )?
            {
            otherlv_0=(Token)match(input,13,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getExplicitCoordinatesAccess().getXKeyword_0());
            		
            otherlv_1=(Token)match(input,14,FOLLOW_7); 

            			newLeafNode(otherlv_1, grammarAccess.getExplicitCoordinatesAccess().getEqualsSignKeyword_1());
            		
            // InternalDomainmodel.g:317:3: ( (lv_x_2_0= RULE_INT ) )
            // InternalDomainmodel.g:318:4: (lv_x_2_0= RULE_INT )
            {
            // InternalDomainmodel.g:318:4: (lv_x_2_0= RULE_INT )
            // InternalDomainmodel.g:319:5: lv_x_2_0= RULE_INT
            {
            lv_x_2_0=(Token)match(input,RULE_INT,FOLLOW_8); 

            					newLeafNode(lv_x_2_0, grammarAccess.getExplicitCoordinatesAccess().getXINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getExplicitCoordinatesRule());
            					}
            					setWithLastConsumed(
            						current,
            						"x",
            						lv_x_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,15,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getExplicitCoordinatesAccess().getYKeyword_3());
            		
            otherlv_4=(Token)match(input,14,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getExplicitCoordinatesAccess().getEqualsSignKeyword_4());
            		
            // InternalDomainmodel.g:343:3: ( (lv_y_5_0= RULE_INT ) )
            // InternalDomainmodel.g:344:4: (lv_y_5_0= RULE_INT )
            {
            // InternalDomainmodel.g:344:4: (lv_y_5_0= RULE_INT )
            // InternalDomainmodel.g:345:5: lv_y_5_0= RULE_INT
            {
            lv_y_5_0=(Token)match(input,RULE_INT,FOLLOW_9); 

            					newLeafNode(lv_y_5_0, grammarAccess.getExplicitCoordinatesAccess().getYINTTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getExplicitCoordinatesRule());
            					}
            					setWithLastConsumed(
            						current,
            						"y",
            						lv_y_5_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalDomainmodel.g:361:3: (otherlv_6= 'z' otherlv_7= '=' ( (lv_z_8_0= RULE_INT ) ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==16) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalDomainmodel.g:362:4: otherlv_6= 'z' otherlv_7= '=' ( (lv_z_8_0= RULE_INT ) )
                    {
                    otherlv_6=(Token)match(input,16,FOLLOW_6); 

                    				newLeafNode(otherlv_6, grammarAccess.getExplicitCoordinatesAccess().getZKeyword_6_0());
                    			
                    otherlv_7=(Token)match(input,14,FOLLOW_7); 

                    				newLeafNode(otherlv_7, grammarAccess.getExplicitCoordinatesAccess().getEqualsSignKeyword_6_1());
                    			
                    // InternalDomainmodel.g:370:4: ( (lv_z_8_0= RULE_INT ) )
                    // InternalDomainmodel.g:371:5: (lv_z_8_0= RULE_INT )
                    {
                    // InternalDomainmodel.g:371:5: (lv_z_8_0= RULE_INT )
                    // InternalDomainmodel.g:372:6: lv_z_8_0= RULE_INT
                    {
                    lv_z_8_0=(Token)match(input,RULE_INT,FOLLOW_2); 

                    						newLeafNode(lv_z_8_0, grammarAccess.getExplicitCoordinatesAccess().getZINTTerminalRuleCall_6_2_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getExplicitCoordinatesRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"z",
                    							lv_z_8_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExplicitCoordinates"


    // $ANTLR start "entryRuleSimpleCoordinates"
    // InternalDomainmodel.g:393:1: entryRuleSimpleCoordinates returns [EObject current=null] : iv_ruleSimpleCoordinates= ruleSimpleCoordinates EOF ;
    public final EObject entryRuleSimpleCoordinates() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSimpleCoordinates = null;


        try {
            // InternalDomainmodel.g:393:58: (iv_ruleSimpleCoordinates= ruleSimpleCoordinates EOF )
            // InternalDomainmodel.g:394:2: iv_ruleSimpleCoordinates= ruleSimpleCoordinates EOF
            {
             newCompositeNode(grammarAccess.getSimpleCoordinatesRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSimpleCoordinates=ruleSimpleCoordinates();

            state._fsp--;

             current =iv_ruleSimpleCoordinates; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSimpleCoordinates"


    // $ANTLR start "ruleSimpleCoordinates"
    // InternalDomainmodel.g:400:1: ruleSimpleCoordinates returns [EObject current=null] : ( ( (lv_x_0_0= RULE_INT ) ) ( (lv_y_1_0= RULE_INT ) ) ( (lv_z_2_0= RULE_INT ) )? ) ;
    public final EObject ruleSimpleCoordinates() throws RecognitionException {
        EObject current = null;

        Token lv_x_0_0=null;
        Token lv_y_1_0=null;
        Token lv_z_2_0=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:406:2: ( ( ( (lv_x_0_0= RULE_INT ) ) ( (lv_y_1_0= RULE_INT ) ) ( (lv_z_2_0= RULE_INT ) )? ) )
            // InternalDomainmodel.g:407:2: ( ( (lv_x_0_0= RULE_INT ) ) ( (lv_y_1_0= RULE_INT ) ) ( (lv_z_2_0= RULE_INT ) )? )
            {
            // InternalDomainmodel.g:407:2: ( ( (lv_x_0_0= RULE_INT ) ) ( (lv_y_1_0= RULE_INT ) ) ( (lv_z_2_0= RULE_INT ) )? )
            // InternalDomainmodel.g:408:3: ( (lv_x_0_0= RULE_INT ) ) ( (lv_y_1_0= RULE_INT ) ) ( (lv_z_2_0= RULE_INT ) )?
            {
            // InternalDomainmodel.g:408:3: ( (lv_x_0_0= RULE_INT ) )
            // InternalDomainmodel.g:409:4: (lv_x_0_0= RULE_INT )
            {
            // InternalDomainmodel.g:409:4: (lv_x_0_0= RULE_INT )
            // InternalDomainmodel.g:410:5: lv_x_0_0= RULE_INT
            {
            lv_x_0_0=(Token)match(input,RULE_INT,FOLLOW_7); 

            					newLeafNode(lv_x_0_0, grammarAccess.getSimpleCoordinatesAccess().getXINTTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSimpleCoordinatesRule());
            					}
            					setWithLastConsumed(
            						current,
            						"x",
            						lv_x_0_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalDomainmodel.g:426:3: ( (lv_y_1_0= RULE_INT ) )
            // InternalDomainmodel.g:427:4: (lv_y_1_0= RULE_INT )
            {
            // InternalDomainmodel.g:427:4: (lv_y_1_0= RULE_INT )
            // InternalDomainmodel.g:428:5: lv_y_1_0= RULE_INT
            {
            lv_y_1_0=(Token)match(input,RULE_INT,FOLLOW_10); 

            					newLeafNode(lv_y_1_0, grammarAccess.getSimpleCoordinatesAccess().getYINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSimpleCoordinatesRule());
            					}
            					setWithLastConsumed(
            						current,
            						"y",
            						lv_y_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalDomainmodel.g:444:3: ( (lv_z_2_0= RULE_INT ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==RULE_INT) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalDomainmodel.g:445:4: (lv_z_2_0= RULE_INT )
                    {
                    // InternalDomainmodel.g:445:4: (lv_z_2_0= RULE_INT )
                    // InternalDomainmodel.g:446:5: lv_z_2_0= RULE_INT
                    {
                    lv_z_2_0=(Token)match(input,RULE_INT,FOLLOW_2); 

                    					newLeafNode(lv_z_2_0, grammarAccess.getSimpleCoordinatesAccess().getZINTTerminalRuleCall_2_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getSimpleCoordinatesRule());
                    					}
                    					setWithLastConsumed(
                    						current,
                    						"z",
                    						lv_z_2_0,
                    						"org.eclipse.xtext.common.Terminals.INT");
                    				

                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSimpleCoordinates"


    // $ANTLR start "entryRuleCreateMap"
    // InternalDomainmodel.g:466:1: entryRuleCreateMap returns [EObject current=null] : iv_ruleCreateMap= ruleCreateMap EOF ;
    public final EObject entryRuleCreateMap() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateMap = null;


        try {
            // InternalDomainmodel.g:466:50: (iv_ruleCreateMap= ruleCreateMap EOF )
            // InternalDomainmodel.g:467:2: iv_ruleCreateMap= ruleCreateMap EOF
            {
             newCompositeNode(grammarAccess.getCreateMapRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCreateMap=ruleCreateMap();

            state._fsp--;

             current =iv_ruleCreateMap; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCreateMap"


    // $ANTLR start "ruleCreateMap"
    // InternalDomainmodel.g:473:1: ruleCreateMap returns [EObject current=null] : (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')' ) ;
    public final EObject ruleCreateMap() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_x_4_0=null;
        Token otherlv_5=null;
        Token lv_y_6_0=null;
        Token otherlv_7=null;
        Token lv_z_8_0=null;
        Token otherlv_9=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:479:2: ( (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')' ) )
            // InternalDomainmodel.g:480:2: (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')' )
            {
            // InternalDomainmodel.g:480:2: (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')' )
            // InternalDomainmodel.g:481:3: otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')'
            {
            otherlv_0=(Token)match(input,17,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateMapAccess().getCreateMapKeyword_0());
            		
            // InternalDomainmodel.g:485:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:486:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:486:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:487:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCreateMapAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateMapRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,11,FOLLOW_13); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateMapAccess().getLeftParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,18,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getCreateMapAccess().getXKeyword_3());
            		
            // InternalDomainmodel.g:511:3: ( (lv_x_4_0= RULE_INT ) )
            // InternalDomainmodel.g:512:4: (lv_x_4_0= RULE_INT )
            {
            // InternalDomainmodel.g:512:4: (lv_x_4_0= RULE_INT )
            // InternalDomainmodel.g:513:5: lv_x_4_0= RULE_INT
            {
            lv_x_4_0=(Token)match(input,RULE_INT,FOLLOW_14); 

            					newLeafNode(lv_x_4_0, grammarAccess.getCreateMapAccess().getXINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateMapRule());
            					}
            					setWithLastConsumed(
            						current,
            						"x",
            						lv_x_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,19,FOLLOW_7); 

            			newLeafNode(otherlv_5, grammarAccess.getCreateMapAccess().getYKeyword_5());
            		
            // InternalDomainmodel.g:533:3: ( (lv_y_6_0= RULE_INT ) )
            // InternalDomainmodel.g:534:4: (lv_y_6_0= RULE_INT )
            {
            // InternalDomainmodel.g:534:4: (lv_y_6_0= RULE_INT )
            // InternalDomainmodel.g:535:5: lv_y_6_0= RULE_INT
            {
            lv_y_6_0=(Token)match(input,RULE_INT,FOLLOW_15); 

            					newLeafNode(lv_y_6_0, grammarAccess.getCreateMapAccess().getYINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateMapRule());
            					}
            					setWithLastConsumed(
            						current,
            						"y",
            						lv_y_6_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_7=(Token)match(input,20,FOLLOW_7); 

            			newLeafNode(otherlv_7, grammarAccess.getCreateMapAccess().getZKeyword_7());
            		
            // InternalDomainmodel.g:555:3: ( (lv_z_8_0= RULE_INT ) )
            // InternalDomainmodel.g:556:4: (lv_z_8_0= RULE_INT )
            {
            // InternalDomainmodel.g:556:4: (lv_z_8_0= RULE_INT )
            // InternalDomainmodel.g:557:5: lv_z_8_0= RULE_INT
            {
            lv_z_8_0=(Token)match(input,RULE_INT,FOLLOW_5); 

            					newLeafNode(lv_z_8_0, grammarAccess.getCreateMapAccess().getZINTTerminalRuleCall_8_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateMapRule());
            					}
            					setWithLastConsumed(
            						current,
            						"z",
            						lv_z_8_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_9=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getCreateMapAccess().getRightParenthesisKeyword_9());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCreateMap"


    // $ANTLR start "entryRuleCreatePayload"
    // InternalDomainmodel.g:581:1: entryRuleCreatePayload returns [EObject current=null] : iv_ruleCreatePayload= ruleCreatePayload EOF ;
    public final EObject entryRuleCreatePayload() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreatePayload = null;


        try {
            // InternalDomainmodel.g:581:54: (iv_ruleCreatePayload= ruleCreatePayload EOF )
            // InternalDomainmodel.g:582:2: iv_ruleCreatePayload= ruleCreatePayload EOF
            {
             newCompositeNode(grammarAccess.getCreatePayloadRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCreatePayload=ruleCreatePayload();

            state._fsp--;

             current =iv_ruleCreatePayload; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCreatePayload"


    // $ANTLR start "ruleCreatePayload"
    // InternalDomainmodel.g:588:1: ruleCreatePayload returns [EObject current=null] : (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'weight =' ( (lv_weight_4_0= RULE_INT ) ) otherlv_5= 'size =' ( (lv_size_6_0= RULE_INT ) ) otherlv_7= ')' ) ;
    public final EObject ruleCreatePayload() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_weight_4_0=null;
        Token otherlv_5=null;
        Token lv_size_6_0=null;
        Token otherlv_7=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:594:2: ( (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'weight =' ( (lv_weight_4_0= RULE_INT ) ) otherlv_5= 'size =' ( (lv_size_6_0= RULE_INT ) ) otherlv_7= ')' ) )
            // InternalDomainmodel.g:595:2: (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'weight =' ( (lv_weight_4_0= RULE_INT ) ) otherlv_5= 'size =' ( (lv_size_6_0= RULE_INT ) ) otherlv_7= ')' )
            {
            // InternalDomainmodel.g:595:2: (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'weight =' ( (lv_weight_4_0= RULE_INT ) ) otherlv_5= 'size =' ( (lv_size_6_0= RULE_INT ) ) otherlv_7= ')' )
            // InternalDomainmodel.g:596:3: otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'weight =' ( (lv_weight_4_0= RULE_INT ) ) otherlv_5= 'size =' ( (lv_size_6_0= RULE_INT ) ) otherlv_7= ')'
            {
            otherlv_0=(Token)match(input,21,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getCreatePayloadAccess().getCreatePayloadKeyword_0());
            		
            // InternalDomainmodel.g:600:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:601:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:601:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:602:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCreatePayloadAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreatePayloadRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,11,FOLLOW_16); 

            			newLeafNode(otherlv_2, grammarAccess.getCreatePayloadAccess().getLeftParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,22,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getCreatePayloadAccess().getWeightKeyword_3());
            		
            // InternalDomainmodel.g:626:3: ( (lv_weight_4_0= RULE_INT ) )
            // InternalDomainmodel.g:627:4: (lv_weight_4_0= RULE_INT )
            {
            // InternalDomainmodel.g:627:4: (lv_weight_4_0= RULE_INT )
            // InternalDomainmodel.g:628:5: lv_weight_4_0= RULE_INT
            {
            lv_weight_4_0=(Token)match(input,RULE_INT,FOLLOW_17); 

            					newLeafNode(lv_weight_4_0, grammarAccess.getCreatePayloadAccess().getWeightINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreatePayloadRule());
            					}
            					setWithLastConsumed(
            						current,
            						"weight",
            						lv_weight_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,23,FOLLOW_7); 

            			newLeafNode(otherlv_5, grammarAccess.getCreatePayloadAccess().getSizeKeyword_5());
            		
            // InternalDomainmodel.g:648:3: ( (lv_size_6_0= RULE_INT ) )
            // InternalDomainmodel.g:649:4: (lv_size_6_0= RULE_INT )
            {
            // InternalDomainmodel.g:649:4: (lv_size_6_0= RULE_INT )
            // InternalDomainmodel.g:650:5: lv_size_6_0= RULE_INT
            {
            lv_size_6_0=(Token)match(input,RULE_INT,FOLLOW_5); 

            					newLeafNode(lv_size_6_0, grammarAccess.getCreatePayloadAccess().getSizeINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreatePayloadRule());
            					}
            					setWithLastConsumed(
            						current,
            						"size",
            						lv_size_6_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_7=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getCreatePayloadAccess().getRightParenthesisKeyword_7());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCreatePayload"


    // $ANTLR start "entryRuleCreateDrone"
    // InternalDomainmodel.g:674:1: entryRuleCreateDrone returns [EObject current=null] : iv_ruleCreateDrone= ruleCreateDrone EOF ;
    public final EObject entryRuleCreateDrone() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateDrone = null;


        try {
            // InternalDomainmodel.g:674:52: (iv_ruleCreateDrone= ruleCreateDrone EOF )
            // InternalDomainmodel.g:675:2: iv_ruleCreateDrone= ruleCreateDrone EOF
            {
             newCompositeNode(grammarAccess.getCreateDroneRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCreateDrone=ruleCreateDrone();

            state._fsp--;

             current =iv_ruleCreateDrone; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCreateDrone"


    // $ANTLR start "ruleCreateDrone"
    // InternalDomainmodel.g:681:1: ruleCreateDrone returns [EObject current=null] : (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? ( (lv_movements_17_0= ruleMoveCommand ) )* otherlv_18= ')' ) ;
    public final EObject ruleCreateDrone() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_speed_4_0=null;
        Token otherlv_5=null;
        Token lv_weight_6_0=null;
        Token otherlv_7=null;
        Token lv_lift_8_0=null;
        Token otherlv_9=null;
        Token lv_energy_10_0=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        Token otherlv_16=null;
        Token otherlv_18=null;
        EObject lv_start_12_0 = null;

        EObject lv_end_14_0 = null;

        EObject lv_movements_17_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:687:2: ( (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? ( (lv_movements_17_0= ruleMoveCommand ) )* otherlv_18= ')' ) )
            // InternalDomainmodel.g:688:2: (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? ( (lv_movements_17_0= ruleMoveCommand ) )* otherlv_18= ')' )
            {
            // InternalDomainmodel.g:688:2: (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? ( (lv_movements_17_0= ruleMoveCommand ) )* otherlv_18= ')' )
            // InternalDomainmodel.g:689:3: otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? ( (lv_movements_17_0= ruleMoveCommand ) )* otherlv_18= ')'
            {
            otherlv_0=(Token)match(input,24,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateDroneAccess().getCreateDroneKeyword_0());
            		
            // InternalDomainmodel.g:693:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:694:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:694:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:695:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCreateDroneAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateDroneRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,11,FOLLOW_18); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateDroneAccess().getLeftParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,25,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getCreateDroneAccess().getSpeedKeyword_3());
            		
            // InternalDomainmodel.g:719:3: ( (lv_speed_4_0= RULE_INT ) )
            // InternalDomainmodel.g:720:4: (lv_speed_4_0= RULE_INT )
            {
            // InternalDomainmodel.g:720:4: (lv_speed_4_0= RULE_INT )
            // InternalDomainmodel.g:721:5: lv_speed_4_0= RULE_INT
            {
            lv_speed_4_0=(Token)match(input,RULE_INT,FOLLOW_16); 

            					newLeafNode(lv_speed_4_0, grammarAccess.getCreateDroneAccess().getSpeedINTTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateDroneRule());
            					}
            					setWithLastConsumed(
            						current,
            						"speed",
            						lv_speed_4_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_5=(Token)match(input,22,FOLLOW_7); 

            			newLeafNode(otherlv_5, grammarAccess.getCreateDroneAccess().getWeightKeyword_5());
            		
            // InternalDomainmodel.g:741:3: ( (lv_weight_6_0= RULE_INT ) )
            // InternalDomainmodel.g:742:4: (lv_weight_6_0= RULE_INT )
            {
            // InternalDomainmodel.g:742:4: (lv_weight_6_0= RULE_INT )
            // InternalDomainmodel.g:743:5: lv_weight_6_0= RULE_INT
            {
            lv_weight_6_0=(Token)match(input,RULE_INT,FOLLOW_19); 

            					newLeafNode(lv_weight_6_0, grammarAccess.getCreateDroneAccess().getWeightINTTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateDroneRule());
            					}
            					setWithLastConsumed(
            						current,
            						"weight",
            						lv_weight_6_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_7=(Token)match(input,26,FOLLOW_7); 

            			newLeafNode(otherlv_7, grammarAccess.getCreateDroneAccess().getLiftKeyword_7());
            		
            // InternalDomainmodel.g:763:3: ( (lv_lift_8_0= RULE_INT ) )
            // InternalDomainmodel.g:764:4: (lv_lift_8_0= RULE_INT )
            {
            // InternalDomainmodel.g:764:4: (lv_lift_8_0= RULE_INT )
            // InternalDomainmodel.g:765:5: lv_lift_8_0= RULE_INT
            {
            lv_lift_8_0=(Token)match(input,RULE_INT,FOLLOW_20); 

            					newLeafNode(lv_lift_8_0, grammarAccess.getCreateDroneAccess().getLiftINTTerminalRuleCall_8_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateDroneRule());
            					}
            					setWithLastConsumed(
            						current,
            						"lift",
            						lv_lift_8_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_9=(Token)match(input,27,FOLLOW_7); 

            			newLeafNode(otherlv_9, grammarAccess.getCreateDroneAccess().getEnergyKeyword_9());
            		
            // InternalDomainmodel.g:785:3: ( (lv_energy_10_0= RULE_INT ) )
            // InternalDomainmodel.g:786:4: (lv_energy_10_0= RULE_INT )
            {
            // InternalDomainmodel.g:786:4: (lv_energy_10_0= RULE_INT )
            // InternalDomainmodel.g:787:5: lv_energy_10_0= RULE_INT
            {
            lv_energy_10_0=(Token)match(input,RULE_INT,FOLLOW_21); 

            					newLeafNode(lv_energy_10_0, grammarAccess.getCreateDroneAccess().getEnergyINTTerminalRuleCall_10_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateDroneRule());
            					}
            					setWithLastConsumed(
            						current,
            						"energy",
            						lv_energy_10_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_11=(Token)match(input,28,FOLLOW_12); 

            			newLeafNode(otherlv_11, grammarAccess.getCreateDroneAccess().getStartKeyword_11());
            		
            // InternalDomainmodel.g:807:3: ( (lv_start_12_0= ruleCoordinates ) )
            // InternalDomainmodel.g:808:4: (lv_start_12_0= ruleCoordinates )
            {
            // InternalDomainmodel.g:808:4: (lv_start_12_0= ruleCoordinates )
            // InternalDomainmodel.g:809:5: lv_start_12_0= ruleCoordinates
            {

            					newCompositeNode(grammarAccess.getCreateDroneAccess().getStartCoordinatesParserRuleCall_12_0());
            				
            pushFollow(FOLLOW_22);
            lv_start_12_0=ruleCoordinates();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCreateDroneRule());
            					}
            					set(
            						current,
            						"start",
            						lv_start_12_0,
            						"mde.coursework.group_ad.Domainmodel.Coordinates");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_13=(Token)match(input,29,FOLLOW_12); 

            			newLeafNode(otherlv_13, grammarAccess.getCreateDroneAccess().getEndKeyword_13());
            		
            // InternalDomainmodel.g:830:3: ( (lv_end_14_0= ruleCoordinates ) )
            // InternalDomainmodel.g:831:4: (lv_end_14_0= ruleCoordinates )
            {
            // InternalDomainmodel.g:831:4: (lv_end_14_0= ruleCoordinates )
            // InternalDomainmodel.g:832:5: lv_end_14_0= ruleCoordinates
            {

            					newCompositeNode(grammarAccess.getCreateDroneAccess().getEndCoordinatesParserRuleCall_14_0());
            				
            pushFollow(FOLLOW_23);
            lv_end_14_0=ruleCoordinates();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCreateDroneRule());
            					}
            					set(
            						current,
            						"end",
            						lv_end_14_0,
            						"mde.coursework.group_ad.Domainmodel.Coordinates");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalDomainmodel.g:849:3: (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==30) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalDomainmodel.g:850:4: otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) )
                    {
                    otherlv_15=(Token)match(input,30,FOLLOW_11); 

                    				newLeafNode(otherlv_15, grammarAccess.getCreateDroneAccess().getPayloadKeyword_15_0());
                    			
                    // InternalDomainmodel.g:854:4: ( (otherlv_16= RULE_ID ) )
                    // InternalDomainmodel.g:855:5: (otherlv_16= RULE_ID )
                    {
                    // InternalDomainmodel.g:855:5: (otherlv_16= RULE_ID )
                    // InternalDomainmodel.g:856:6: otherlv_16= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCreateDroneRule());
                    						}
                    					
                    otherlv_16=(Token)match(input,RULE_ID,FOLLOW_24); 

                    						newLeafNode(otherlv_16, grammarAccess.getCreateDroneAccess().getPayloadCreatePayloadCrossReference_15_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDomainmodel.g:868:3: ( (lv_movements_17_0= ruleMoveCommand ) )*
            loop7:
            do {
                int alt7=2;
                int LA7_0 = input.LA(1);

                if ( (LA7_0==31) ) {
                    alt7=1;
                }


                switch (alt7) {
            	case 1 :
            	    // InternalDomainmodel.g:869:4: (lv_movements_17_0= ruleMoveCommand )
            	    {
            	    // InternalDomainmodel.g:869:4: (lv_movements_17_0= ruleMoveCommand )
            	    // InternalDomainmodel.g:870:5: lv_movements_17_0= ruleMoveCommand
            	    {

            	    					newCompositeNode(grammarAccess.getCreateDroneAccess().getMovementsMoveCommandParserRuleCall_16_0());
            	    				
            	    pushFollow(FOLLOW_24);
            	    lv_movements_17_0=ruleMoveCommand();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCreateDroneRule());
            	    					}
            	    					add(
            	    						current,
            	    						"movements",
            	    						lv_movements_17_0,
            	    						"mde.coursework.group_ad.Domainmodel.MoveCommand");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop7;
                }
            } while (true);

            otherlv_18=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_18, grammarAccess.getCreateDroneAccess().getRightParenthesisKeyword_17());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCreateDrone"


    // $ANTLR start "entryRuleMoveCommand"
    // InternalDomainmodel.g:895:1: entryRuleMoveCommand returns [EObject current=null] : iv_ruleMoveCommand= ruleMoveCommand EOF ;
    public final EObject entryRuleMoveCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMoveCommand = null;


        try {
            // InternalDomainmodel.g:895:52: (iv_ruleMoveCommand= ruleMoveCommand EOF )
            // InternalDomainmodel.g:896:2: iv_ruleMoveCommand= ruleMoveCommand EOF
            {
             newCompositeNode(grammarAccess.getMoveCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMoveCommand=ruleMoveCommand();

            state._fsp--;

             current =iv_ruleMoveCommand; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleMoveCommand"


    // $ANTLR start "ruleMoveCommand"
    // InternalDomainmodel.g:902:1: ruleMoveCommand returns [EObject current=null] : (otherlv_0= 'move' ( (otherlv_1= RULE_ID ) ) ( (lv_direction_2_0= ruleDirection ) ) ( (lv_distance_3_0= RULE_INT ) ) ) ;
    public final EObject ruleMoveCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_distance_3_0=null;
        AntlrDatatypeRuleToken lv_direction_2_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:908:2: ( (otherlv_0= 'move' ( (otherlv_1= RULE_ID ) ) ( (lv_direction_2_0= ruleDirection ) ) ( (lv_distance_3_0= RULE_INT ) ) ) )
            // InternalDomainmodel.g:909:2: (otherlv_0= 'move' ( (otherlv_1= RULE_ID ) ) ( (lv_direction_2_0= ruleDirection ) ) ( (lv_distance_3_0= RULE_INT ) ) )
            {
            // InternalDomainmodel.g:909:2: (otherlv_0= 'move' ( (otherlv_1= RULE_ID ) ) ( (lv_direction_2_0= ruleDirection ) ) ( (lv_distance_3_0= RULE_INT ) ) )
            // InternalDomainmodel.g:910:3: otherlv_0= 'move' ( (otherlv_1= RULE_ID ) ) ( (lv_direction_2_0= ruleDirection ) ) ( (lv_distance_3_0= RULE_INT ) )
            {
            otherlv_0=(Token)match(input,31,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getMoveCommandAccess().getMoveKeyword_0());
            		
            // InternalDomainmodel.g:914:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:915:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:915:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:916:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMoveCommandRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_25); 

            					newLeafNode(otherlv_1, grammarAccess.getMoveCommandAccess().getDroneCreateDroneCrossReference_1_0());
            				

            }


            }

            // InternalDomainmodel.g:927:3: ( (lv_direction_2_0= ruleDirection ) )
            // InternalDomainmodel.g:928:4: (lv_direction_2_0= ruleDirection )
            {
            // InternalDomainmodel.g:928:4: (lv_direction_2_0= ruleDirection )
            // InternalDomainmodel.g:929:5: lv_direction_2_0= ruleDirection
            {

            					newCompositeNode(grammarAccess.getMoveCommandAccess().getDirectionDirectionParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_7);
            lv_direction_2_0=ruleDirection();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getMoveCommandRule());
            					}
            					set(
            						current,
            						"direction",
            						lv_direction_2_0,
            						"mde.coursework.group_ad.Domainmodel.Direction");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalDomainmodel.g:946:3: ( (lv_distance_3_0= RULE_INT ) )
            // InternalDomainmodel.g:947:4: (lv_distance_3_0= RULE_INT )
            {
            // InternalDomainmodel.g:947:4: (lv_distance_3_0= RULE_INT )
            // InternalDomainmodel.g:948:5: lv_distance_3_0= RULE_INT
            {
            lv_distance_3_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            					newLeafNode(lv_distance_3_0, grammarAccess.getMoveCommandAccess().getDistanceINTTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMoveCommandRule());
            					}
            					setWithLastConsumed(
            						current,
            						"distance",
            						lv_distance_3_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleMoveCommand"


    // $ANTLR start "entryRuleDirection"
    // InternalDomainmodel.g:968:1: entryRuleDirection returns [String current=null] : iv_ruleDirection= ruleDirection EOF ;
    public final String entryRuleDirection() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleDirection = null;


        try {
            // InternalDomainmodel.g:968:49: (iv_ruleDirection= ruleDirection EOF )
            // InternalDomainmodel.g:969:2: iv_ruleDirection= ruleDirection EOF
            {
             newCompositeNode(grammarAccess.getDirectionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDirection=ruleDirection();

            state._fsp--;

             current =iv_ruleDirection.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDirection"


    // $ANTLR start "ruleDirection"
    // InternalDomainmodel.g:975:1: ruleDirection returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'up' | kw= 'down' | kw= 'left' | kw= 'right' | kw= 'forward' | kw= 'backward' ) ;
    public final AntlrDatatypeRuleToken ruleDirection() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:981:2: ( (kw= 'up' | kw= 'down' | kw= 'left' | kw= 'right' | kw= 'forward' | kw= 'backward' ) )
            // InternalDomainmodel.g:982:2: (kw= 'up' | kw= 'down' | kw= 'left' | kw= 'right' | kw= 'forward' | kw= 'backward' )
            {
            // InternalDomainmodel.g:982:2: (kw= 'up' | kw= 'down' | kw= 'left' | kw= 'right' | kw= 'forward' | kw= 'backward' )
            int alt8=6;
            switch ( input.LA(1) ) {
            case 32:
                {
                alt8=1;
                }
                break;
            case 33:
                {
                alt8=2;
                }
                break;
            case 34:
                {
                alt8=3;
                }
                break;
            case 35:
                {
                alt8=4;
                }
                break;
            case 36:
                {
                alt8=5;
                }
                break;
            case 37:
                {
                alt8=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }

            switch (alt8) {
                case 1 :
                    // InternalDomainmodel.g:983:3: kw= 'up'
                    {
                    kw=(Token)match(input,32,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getDirectionAccess().getUpKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:989:3: kw= 'down'
                    {
                    kw=(Token)match(input,33,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getDirectionAccess().getDownKeyword_1());
                    		

                    }
                    break;
                case 3 :
                    // InternalDomainmodel.g:995:3: kw= 'left'
                    {
                    kw=(Token)match(input,34,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getDirectionAccess().getLeftKeyword_2());
                    		

                    }
                    break;
                case 4 :
                    // InternalDomainmodel.g:1001:3: kw= 'right'
                    {
                    kw=(Token)match(input,35,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getDirectionAccess().getRightKeyword_3());
                    		

                    }
                    break;
                case 5 :
                    // InternalDomainmodel.g:1007:3: kw= 'forward'
                    {
                    kw=(Token)match(input,36,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getDirectionAccess().getForwardKeyword_4());
                    		

                    }
                    break;
                case 6 :
                    // InternalDomainmodel.g:1013:3: kw= 'backward'
                    {
                    kw=(Token)match(input,37,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getDirectionAccess().getBackwardKeyword_5());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDirection"


    // $ANTLR start "entryRuleEnvironmentDimension"
    // InternalDomainmodel.g:1022:1: entryRuleEnvironmentDimension returns [String current=null] : iv_ruleEnvironmentDimension= ruleEnvironmentDimension EOF ;
    public final String entryRuleEnvironmentDimension() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEnvironmentDimension = null;


        try {
            // InternalDomainmodel.g:1022:60: (iv_ruleEnvironmentDimension= ruleEnvironmentDimension EOF )
            // InternalDomainmodel.g:1023:2: iv_ruleEnvironmentDimension= ruleEnvironmentDimension EOF
            {
             newCompositeNode(grammarAccess.getEnvironmentDimensionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEnvironmentDimension=ruleEnvironmentDimension();

            state._fsp--;

             current =iv_ruleEnvironmentDimension.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEnvironmentDimension"


    // $ANTLR start "ruleEnvironmentDimension"
    // InternalDomainmodel.g:1029:1: ruleEnvironmentDimension returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= '2D' | kw= '3D' ) ;
    public final AntlrDatatypeRuleToken ruleEnvironmentDimension() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1035:2: ( (kw= '2D' | kw= '3D' ) )
            // InternalDomainmodel.g:1036:2: (kw= '2D' | kw= '3D' )
            {
            // InternalDomainmodel.g:1036:2: (kw= '2D' | kw= '3D' )
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==38) ) {
                alt9=1;
            }
            else if ( (LA9_0==39) ) {
                alt9=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }
            switch (alt9) {
                case 1 :
                    // InternalDomainmodel.g:1037:3: kw= '2D'
                    {
                    kw=(Token)match(input,38,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEnvironmentDimensionAccess().getDKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:1043:3: kw= '3D'
                    {
                    kw=(Token)match(input,39,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEnvironmentDimensionAccess().getDKeyword_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEnvironmentDimension"


    // $ANTLR start "entryRuleEnvironmentInteraction"
    // InternalDomainmodel.g:1052:1: entryRuleEnvironmentInteraction returns [String current=null] : iv_ruleEnvironmentInteraction= ruleEnvironmentInteraction EOF ;
    public final String entryRuleEnvironmentInteraction() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEnvironmentInteraction = null;


        try {
            // InternalDomainmodel.g:1052:62: (iv_ruleEnvironmentInteraction= ruleEnvironmentInteraction EOF )
            // InternalDomainmodel.g:1053:2: iv_ruleEnvironmentInteraction= ruleEnvironmentInteraction EOF
            {
             newCompositeNode(grammarAccess.getEnvironmentInteractionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEnvironmentInteraction=ruleEnvironmentInteraction();

            state._fsp--;

             current =iv_ruleEnvironmentInteraction.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEnvironmentInteraction"


    // $ANTLR start "ruleEnvironmentInteraction"
    // InternalDomainmodel.g:1059:1: ruleEnvironmentInteraction returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'Manual' | kw= 'Automatic' ) ;
    public final AntlrDatatypeRuleToken ruleEnvironmentInteraction() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1065:2: ( (kw= 'Manual' | kw= 'Automatic' ) )
            // InternalDomainmodel.g:1066:2: (kw= 'Manual' | kw= 'Automatic' )
            {
            // InternalDomainmodel.g:1066:2: (kw= 'Manual' | kw= 'Automatic' )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==40) ) {
                alt10=1;
            }
            else if ( (LA10_0==41) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalDomainmodel.g:1067:3: kw= 'Manual'
                    {
                    kw=(Token)match(input,40,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEnvironmentInteractionAccess().getManualKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:1073:3: kw= 'Automatic'
                    {
                    kw=(Token)match(input,41,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEnvironmentInteractionAccess().getAutomaticKeyword_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEnvironmentInteraction"


    // $ANTLR start "entryRuleConfigCommand"
    // InternalDomainmodel.g:1082:1: entryRuleConfigCommand returns [EObject current=null] : iv_ruleConfigCommand= ruleConfigCommand EOF ;
    public final EObject entryRuleConfigCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConfigCommand = null;


        try {
            // InternalDomainmodel.g:1082:54: (iv_ruleConfigCommand= ruleConfigCommand EOF )
            // InternalDomainmodel.g:1083:2: iv_ruleConfigCommand= ruleConfigCommand EOF
            {
             newCompositeNode(grammarAccess.getConfigCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConfigCommand=ruleConfigCommand();

            state._fsp--;

             current =iv_ruleConfigCommand; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleConfigCommand"


    // $ANTLR start "ruleConfigCommand"
    // InternalDomainmodel.g:1089:1: ruleConfigCommand returns [EObject current=null] : (otherlv_0= 'config' ( ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) | ( (lv_interactionCommand_2_0= ruleInteractionCommand ) ) ) ) ;
    public final EObject ruleConfigCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_dimensionCommand_1_0 = null;

        EObject lv_interactionCommand_2_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:1095:2: ( (otherlv_0= 'config' ( ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) | ( (lv_interactionCommand_2_0= ruleInteractionCommand ) ) ) ) )
            // InternalDomainmodel.g:1096:2: (otherlv_0= 'config' ( ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) | ( (lv_interactionCommand_2_0= ruleInteractionCommand ) ) ) )
            {
            // InternalDomainmodel.g:1096:2: (otherlv_0= 'config' ( ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) | ( (lv_interactionCommand_2_0= ruleInteractionCommand ) ) ) )
            // InternalDomainmodel.g:1097:3: otherlv_0= 'config' ( ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) | ( (lv_interactionCommand_2_0= ruleInteractionCommand ) ) )
            {
            otherlv_0=(Token)match(input,42,FOLLOW_26); 

            			newLeafNode(otherlv_0, grammarAccess.getConfigCommandAccess().getConfigKeyword_0());
            		
            // InternalDomainmodel.g:1101:3: ( ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) | ( (lv_interactionCommand_2_0= ruleInteractionCommand ) ) )
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==43) ) {
                alt11=1;
            }
            else if ( (LA11_0==44) ) {
                alt11=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }
            switch (alt11) {
                case 1 :
                    // InternalDomainmodel.g:1102:4: ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) )
                    {
                    // InternalDomainmodel.g:1102:4: ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) )
                    // InternalDomainmodel.g:1103:5: (lv_dimensionCommand_1_0= ruleDimensionCommand )
                    {
                    // InternalDomainmodel.g:1103:5: (lv_dimensionCommand_1_0= ruleDimensionCommand )
                    // InternalDomainmodel.g:1104:6: lv_dimensionCommand_1_0= ruleDimensionCommand
                    {

                    						newCompositeNode(grammarAccess.getConfigCommandAccess().getDimensionCommandDimensionCommandParserRuleCall_1_0_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_dimensionCommand_1_0=ruleDimensionCommand();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getConfigCommandRule());
                    						}
                    						set(
                    							current,
                    							"dimensionCommand",
                    							lv_dimensionCommand_1_0,
                    							"mde.coursework.group_ad.Domainmodel.DimensionCommand");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:1122:4: ( (lv_interactionCommand_2_0= ruleInteractionCommand ) )
                    {
                    // InternalDomainmodel.g:1122:4: ( (lv_interactionCommand_2_0= ruleInteractionCommand ) )
                    // InternalDomainmodel.g:1123:5: (lv_interactionCommand_2_0= ruleInteractionCommand )
                    {
                    // InternalDomainmodel.g:1123:5: (lv_interactionCommand_2_0= ruleInteractionCommand )
                    // InternalDomainmodel.g:1124:6: lv_interactionCommand_2_0= ruleInteractionCommand
                    {

                    						newCompositeNode(grammarAccess.getConfigCommandAccess().getInteractionCommandInteractionCommandParserRuleCall_1_1_0());
                    					
                    pushFollow(FOLLOW_2);
                    lv_interactionCommand_2_0=ruleInteractionCommand();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getConfigCommandRule());
                    						}
                    						set(
                    							current,
                    							"interactionCommand",
                    							lv_interactionCommand_2_0,
                    							"mde.coursework.group_ad.Domainmodel.InteractionCommand");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleConfigCommand"


    // $ANTLR start "entryRuleDimensionCommand"
    // InternalDomainmodel.g:1146:1: entryRuleDimensionCommand returns [EObject current=null] : iv_ruleDimensionCommand= ruleDimensionCommand EOF ;
    public final EObject entryRuleDimensionCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDimensionCommand = null;


        try {
            // InternalDomainmodel.g:1146:57: (iv_ruleDimensionCommand= ruleDimensionCommand EOF )
            // InternalDomainmodel.g:1147:2: iv_ruleDimensionCommand= ruleDimensionCommand EOF
            {
             newCompositeNode(grammarAccess.getDimensionCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDimensionCommand=ruleDimensionCommand();

            state._fsp--;

             current =iv_ruleDimensionCommand; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleDimensionCommand"


    // $ANTLR start "ruleDimensionCommand"
    // InternalDomainmodel.g:1153:1: ruleDimensionCommand returns [EObject current=null] : (otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) ) ) ;
    public final EObject ruleDimensionCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        AntlrDatatypeRuleToken lv_dimension_1_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:1159:2: ( (otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) ) ) )
            // InternalDomainmodel.g:1160:2: (otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) ) )
            {
            // InternalDomainmodel.g:1160:2: (otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) ) )
            // InternalDomainmodel.g:1161:3: otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) )
            {
            otherlv_0=(Token)match(input,43,FOLLOW_27); 

            			newLeafNode(otherlv_0, grammarAccess.getDimensionCommandAccess().getDimensionKeyword_0());
            		
            // InternalDomainmodel.g:1165:3: ( (lv_dimension_1_0= ruleEnvironmentDimension ) )
            // InternalDomainmodel.g:1166:4: (lv_dimension_1_0= ruleEnvironmentDimension )
            {
            // InternalDomainmodel.g:1166:4: (lv_dimension_1_0= ruleEnvironmentDimension )
            // InternalDomainmodel.g:1167:5: lv_dimension_1_0= ruleEnvironmentDimension
            {

            					newCompositeNode(grammarAccess.getDimensionCommandAccess().getDimensionEnvironmentDimensionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_dimension_1_0=ruleEnvironmentDimension();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getDimensionCommandRule());
            					}
            					set(
            						current,
            						"dimension",
            						lv_dimension_1_0,
            						"mde.coursework.group_ad.Domainmodel.EnvironmentDimension");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleDimensionCommand"


    // $ANTLR start "entryRuleInteractionCommand"
    // InternalDomainmodel.g:1188:1: entryRuleInteractionCommand returns [EObject current=null] : iv_ruleInteractionCommand= ruleInteractionCommand EOF ;
    public final EObject entryRuleInteractionCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleInteractionCommand = null;


        try {
            // InternalDomainmodel.g:1188:59: (iv_ruleInteractionCommand= ruleInteractionCommand EOF )
            // InternalDomainmodel.g:1189:2: iv_ruleInteractionCommand= ruleInteractionCommand EOF
            {
             newCompositeNode(grammarAccess.getInteractionCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleInteractionCommand=ruleInteractionCommand();

            state._fsp--;

             current =iv_ruleInteractionCommand; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleInteractionCommand"


    // $ANTLR start "ruleInteractionCommand"
    // InternalDomainmodel.g:1195:1: ruleInteractionCommand returns [EObject current=null] : (otherlv_0= 'interaction' ( (lv_interaction_1_0= ruleEnvironmentInteraction ) ) ) ;
    public final EObject ruleInteractionCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        AntlrDatatypeRuleToken lv_interaction_1_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:1201:2: ( (otherlv_0= 'interaction' ( (lv_interaction_1_0= ruleEnvironmentInteraction ) ) ) )
            // InternalDomainmodel.g:1202:2: (otherlv_0= 'interaction' ( (lv_interaction_1_0= ruleEnvironmentInteraction ) ) )
            {
            // InternalDomainmodel.g:1202:2: (otherlv_0= 'interaction' ( (lv_interaction_1_0= ruleEnvironmentInteraction ) ) )
            // InternalDomainmodel.g:1203:3: otherlv_0= 'interaction' ( (lv_interaction_1_0= ruleEnvironmentInteraction ) )
            {
            otherlv_0=(Token)match(input,44,FOLLOW_28); 

            			newLeafNode(otherlv_0, grammarAccess.getInteractionCommandAccess().getInteractionKeyword_0());
            		
            // InternalDomainmodel.g:1207:3: ( (lv_interaction_1_0= ruleEnvironmentInteraction ) )
            // InternalDomainmodel.g:1208:4: (lv_interaction_1_0= ruleEnvironmentInteraction )
            {
            // InternalDomainmodel.g:1208:4: (lv_interaction_1_0= ruleEnvironmentInteraction )
            // InternalDomainmodel.g:1209:5: lv_interaction_1_0= ruleEnvironmentInteraction
            {

            					newCompositeNode(grammarAccess.getInteractionCommandAccess().getInteractionEnvironmentInteractionParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_interaction_1_0=ruleEnvironmentInteraction();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getInteractionCommandRule());
            					}
            					set(
            						current,
            						"interaction",
            						lv_interaction_1_0,
            						"mde.coursework.group_ad.Domainmodel.EnvironmentInteraction");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleInteractionCommand"


    // $ANTLR start "entryRuleCreateObstacle"
    // InternalDomainmodel.g:1230:1: entryRuleCreateObstacle returns [EObject current=null] : iv_ruleCreateObstacle= ruleCreateObstacle EOF ;
    public final EObject entryRuleCreateObstacle() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateObstacle = null;


        try {
            // InternalDomainmodel.g:1230:55: (iv_ruleCreateObstacle= ruleCreateObstacle EOF )
            // InternalDomainmodel.g:1231:2: iv_ruleCreateObstacle= ruleCreateObstacle EOF
            {
             newCompositeNode(grammarAccess.getCreateObstacleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCreateObstacle=ruleCreateObstacle();

            state._fsp--;

             current =iv_ruleCreateObstacle; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCreateObstacle"


    // $ANTLR start "ruleCreateObstacle"
    // InternalDomainmodel.g:1237:1: ruleCreateObstacle returns [EObject current=null] : ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) ) ;
    public final EObject ruleCreateObstacle() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token lv_name_6_0=null;
        Token otherlv_7=null;
        Token lv_path_8_0=null;
        EObject lv_coordinates_3_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:1243:2: ( ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) ) )
            // InternalDomainmodel.g:1244:2: ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) )
            {
            // InternalDomainmodel.g:1244:2: ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) )
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==45) ) {
                int LA13_1 = input.LA(2);

                if ( (LA13_1==RULE_ID) ) {
                    int LA13_2 = input.LA(3);

                    if ( (LA13_2==11) ) {
                        alt13=1;
                    }
                    else if ( (LA13_2==46) ) {
                        alt13=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 13, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 13, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 13, 0, input);

                throw nvae;
            }
            switch (alt13) {
                case 1 :
                    // InternalDomainmodel.g:1245:3: (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' )
                    {
                    // InternalDomainmodel.g:1245:3: (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' )
                    // InternalDomainmodel.g:1246:4: otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')'
                    {
                    otherlv_0=(Token)match(input,45,FOLLOW_11); 

                    				newLeafNode(otherlv_0, grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_0_0());
                    			
                    // InternalDomainmodel.g:1250:4: ( (lv_name_1_0= RULE_ID ) )
                    // InternalDomainmodel.g:1251:5: (lv_name_1_0= RULE_ID )
                    {
                    // InternalDomainmodel.g:1251:5: (lv_name_1_0= RULE_ID )
                    // InternalDomainmodel.g:1252:6: lv_name_1_0= RULE_ID
                    {
                    lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_12); 

                    						newLeafNode(lv_name_1_0, grammarAccess.getCreateObstacleAccess().getNameIDTerminalRuleCall_0_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCreateObstacleRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"name",
                    							lv_name_1_0,
                    							"org.eclipse.xtext.common.Terminals.ID");
                    					

                    }


                    }

                    otherlv_2=(Token)match(input,11,FOLLOW_12); 

                    				newLeafNode(otherlv_2, grammarAccess.getCreateObstacleAccess().getLeftParenthesisKeyword_0_2());
                    			
                    // InternalDomainmodel.g:1272:4: ( (lv_coordinates_3_0= ruleCoordinates ) )+
                    int cnt12=0;
                    loop12:
                    do {
                        int alt12=2;
                        int LA12_0 = input.LA(1);

                        if ( (LA12_0==11) ) {
                            alt12=1;
                        }


                        switch (alt12) {
                    	case 1 :
                    	    // InternalDomainmodel.g:1273:5: (lv_coordinates_3_0= ruleCoordinates )
                    	    {
                    	    // InternalDomainmodel.g:1273:5: (lv_coordinates_3_0= ruleCoordinates )
                    	    // InternalDomainmodel.g:1274:6: lv_coordinates_3_0= ruleCoordinates
                    	    {

                    	    						newCompositeNode(grammarAccess.getCreateObstacleAccess().getCoordinatesCoordinatesParserRuleCall_0_3_0());
                    	    					
                    	    pushFollow(FOLLOW_29);
                    	    lv_coordinates_3_0=ruleCoordinates();

                    	    state._fsp--;


                    	    						if (current==null) {
                    	    							current = createModelElementForParent(grammarAccess.getCreateObstacleRule());
                    	    						}
                    	    						add(
                    	    							current,
                    	    							"coordinates",
                    	    							lv_coordinates_3_0,
                    	    							"mde.coursework.group_ad.Domainmodel.Coordinates");
                    	    						afterParserOrEnumRuleCall();
                    	    					

                    	    }


                    	    }
                    	    break;

                    	default :
                    	    if ( cnt12 >= 1 ) break loop12;
                                EarlyExitException eee =
                                    new EarlyExitException(12, input);
                                throw eee;
                        }
                        cnt12++;
                    } while (true);

                    otherlv_4=(Token)match(input,12,FOLLOW_2); 

                    				newLeafNode(otherlv_4, grammarAccess.getCreateObstacleAccess().getRightParenthesisKeyword_0_4());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:1297:3: (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) )
                    {
                    // InternalDomainmodel.g:1297:3: (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) )
                    // InternalDomainmodel.g:1298:4: otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,45,FOLLOW_11); 

                    				newLeafNode(otherlv_5, grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_1_0());
                    			
                    // InternalDomainmodel.g:1302:4: ( (lv_name_6_0= RULE_ID ) )
                    // InternalDomainmodel.g:1303:5: (lv_name_6_0= RULE_ID )
                    {
                    // InternalDomainmodel.g:1303:5: (lv_name_6_0= RULE_ID )
                    // InternalDomainmodel.g:1304:6: lv_name_6_0= RULE_ID
                    {
                    lv_name_6_0=(Token)match(input,RULE_ID,FOLLOW_30); 

                    						newLeafNode(lv_name_6_0, grammarAccess.getCreateObstacleAccess().getNameIDTerminalRuleCall_1_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCreateObstacleRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"name",
                    							lv_name_6_0,
                    							"org.eclipse.xtext.common.Terminals.ID");
                    					

                    }


                    }

                    otherlv_7=(Token)match(input,46,FOLLOW_31); 

                    				newLeafNode(otherlv_7, grammarAccess.getCreateObstacleAccess().getFromKeyword_1_2());
                    			
                    // InternalDomainmodel.g:1324:4: ( (lv_path_8_0= RULE_STRING ) )
                    // InternalDomainmodel.g:1325:5: (lv_path_8_0= RULE_STRING )
                    {
                    // InternalDomainmodel.g:1325:5: (lv_path_8_0= RULE_STRING )
                    // InternalDomainmodel.g:1326:6: lv_path_8_0= RULE_STRING
                    {
                    lv_path_8_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    						newLeafNode(lv_path_8_0, grammarAccess.getCreateObstacleAccess().getPathSTRINGTerminalRuleCall_1_3_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCreateObstacleRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"path",
                    							lv_path_8_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCreateObstacle"


    // $ANTLR start "entryRuleCreateEnvironment"
    // InternalDomainmodel.g:1347:1: entryRuleCreateEnvironment returns [EObject current=null] : iv_ruleCreateEnvironment= ruleCreateEnvironment EOF ;
    public final EObject entryRuleCreateEnvironment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateEnvironment = null;


        try {
            // InternalDomainmodel.g:1347:58: (iv_ruleCreateEnvironment= ruleCreateEnvironment EOF )
            // InternalDomainmodel.g:1348:2: iv_ruleCreateEnvironment= ruleCreateEnvironment EOF
            {
             newCompositeNode(grammarAccess.getCreateEnvironmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCreateEnvironment=ruleCreateEnvironment();

            state._fsp--;

             current =iv_ruleCreateEnvironment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCreateEnvironment"


    // $ANTLR start "ruleCreateEnvironment"
    // InternalDomainmodel.g:1354:1: ruleCreateEnvironment returns [EObject current=null] : (otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')' ) ;
    public final EObject ruleCreateEnvironment() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token otherlv_13=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1360:2: ( (otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')' ) )
            // InternalDomainmodel.g:1361:2: (otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')' )
            {
            // InternalDomainmodel.g:1361:2: (otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')' )
            // InternalDomainmodel.g:1362:3: otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')'
            {
            otherlv_0=(Token)match(input,47,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateEnvironmentAccess().getCreateEnvironmentKeyword_0());
            		
            // InternalDomainmodel.g:1366:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:1367:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:1367:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:1368:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCreateEnvironmentAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateEnvironmentRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,11,FOLLOW_32); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateEnvironmentAccess().getLeftParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,48,FOLLOW_11); 

            			newLeafNode(otherlv_3, grammarAccess.getCreateEnvironmentAccess().getMapKeyword_3());
            		
            // InternalDomainmodel.g:1392:3: ( (otherlv_4= RULE_ID ) )
            // InternalDomainmodel.g:1393:4: (otherlv_4= RULE_ID )
            {
            // InternalDomainmodel.g:1393:4: (otherlv_4= RULE_ID )
            // InternalDomainmodel.g:1394:5: otherlv_4= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateEnvironmentRule());
            					}
            				
            otherlv_4=(Token)match(input,RULE_ID,FOLLOW_33); 

            					newLeafNode(otherlv_4, grammarAccess.getCreateEnvironmentAccess().getMapCreateMapCrossReference_4_0());
            				

            }


            }

            otherlv_5=(Token)match(input,49,FOLLOW_34); 

            			newLeafNode(otherlv_5, grammarAccess.getCreateEnvironmentAccess().getObstaclesKeyword_5());
            		
            otherlv_6=(Token)match(input,50,FOLLOW_11); 

            			newLeafNode(otherlv_6, grammarAccess.getCreateEnvironmentAccess().getLeftSquareBracketKeyword_6());
            		
            // InternalDomainmodel.g:1413:3: ( (otherlv_7= RULE_ID ) )
            // InternalDomainmodel.g:1414:4: (otherlv_7= RULE_ID )
            {
            // InternalDomainmodel.g:1414:4: (otherlv_7= RULE_ID )
            // InternalDomainmodel.g:1415:5: otherlv_7= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateEnvironmentRule());
            					}
            				
            otherlv_7=(Token)match(input,RULE_ID,FOLLOW_35); 

            					newLeafNode(otherlv_7, grammarAccess.getCreateEnvironmentAccess().getObstaclesCreateObstacleCrossReference_7_0());
            				

            }


            }

            otherlv_8=(Token)match(input,51,FOLLOW_36); 

            			newLeafNode(otherlv_8, grammarAccess.getCreateEnvironmentAccess().getRightSquareBracketKeyword_8());
            		
            otherlv_9=(Token)match(input,52,FOLLOW_34); 

            			newLeafNode(otherlv_9, grammarAccess.getCreateEnvironmentAccess().getDronesKeyword_9());
            		
            otherlv_10=(Token)match(input,50,FOLLOW_11); 

            			newLeafNode(otherlv_10, grammarAccess.getCreateEnvironmentAccess().getLeftSquareBracketKeyword_10());
            		
            // InternalDomainmodel.g:1438:3: ( (otherlv_11= RULE_ID ) )
            // InternalDomainmodel.g:1439:4: (otherlv_11= RULE_ID )
            {
            // InternalDomainmodel.g:1439:4: (otherlv_11= RULE_ID )
            // InternalDomainmodel.g:1440:5: otherlv_11= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateEnvironmentRule());
            					}
            				
            otherlv_11=(Token)match(input,RULE_ID,FOLLOW_35); 

            					newLeafNode(otherlv_11, grammarAccess.getCreateEnvironmentAccess().getDronesCreateDroneCrossReference_11_0());
            				

            }


            }

            otherlv_12=(Token)match(input,51,FOLLOW_5); 

            			newLeafNode(otherlv_12, grammarAccess.getCreateEnvironmentAccess().getRightSquareBracketKeyword_12());
            		
            otherlv_13=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_13, grammarAccess.getCreateEnvironmentAccess().getRightParenthesisKeyword_13());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCreateEnvironment"


    // $ANTLR start "entryRuleAddToEnvironment"
    // InternalDomainmodel.g:1463:1: entryRuleAddToEnvironment returns [EObject current=null] : iv_ruleAddToEnvironment= ruleAddToEnvironment EOF ;
    public final EObject entryRuleAddToEnvironment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAddToEnvironment = null;


        try {
            // InternalDomainmodel.g:1463:57: (iv_ruleAddToEnvironment= ruleAddToEnvironment EOF )
            // InternalDomainmodel.g:1464:2: iv_ruleAddToEnvironment= ruleAddToEnvironment EOF
            {
             newCompositeNode(grammarAccess.getAddToEnvironmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAddToEnvironment=ruleAddToEnvironment();

            state._fsp--;

             current =iv_ruleAddToEnvironment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAddToEnvironment"


    // $ANTLR start "ruleAddToEnvironment"
    // InternalDomainmodel.g:1470:1: ruleAddToEnvironment returns [EObject current=null] : (otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) ) ;
    public final EObject ruleAddToEnvironment() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1476:2: ( (otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) ) )
            // InternalDomainmodel.g:1477:2: (otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) )
            {
            // InternalDomainmodel.g:1477:2: (otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) )
            // InternalDomainmodel.g:1478:3: otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,53,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getAddToEnvironmentAccess().getAddKeyword_0());
            		
            // InternalDomainmodel.g:1482:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:1483:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:1483:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:1484:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAddToEnvironmentRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_37); 

            					newLeafNode(otherlv_1, grammarAccess.getAddToEnvironmentAccess().getElementElementCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,54,FOLLOW_11); 

            			newLeafNode(otherlv_2, grammarAccess.getAddToEnvironmentAccess().getToKeyword_2());
            		
            // InternalDomainmodel.g:1499:3: ( (otherlv_3= RULE_ID ) )
            // InternalDomainmodel.g:1500:4: (otherlv_3= RULE_ID )
            {
            // InternalDomainmodel.g:1500:4: (otherlv_3= RULE_ID )
            // InternalDomainmodel.g:1501:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAddToEnvironmentRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_3, grammarAccess.getAddToEnvironmentAccess().getEnvironmentCreateEnvironmentCrossReference_3_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAddToEnvironment"


    // $ANTLR start "entryRuleRemoveFromEnvironment"
    // InternalDomainmodel.g:1516:1: entryRuleRemoveFromEnvironment returns [EObject current=null] : iv_ruleRemoveFromEnvironment= ruleRemoveFromEnvironment EOF ;
    public final EObject entryRuleRemoveFromEnvironment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRemoveFromEnvironment = null;


        try {
            // InternalDomainmodel.g:1516:62: (iv_ruleRemoveFromEnvironment= ruleRemoveFromEnvironment EOF )
            // InternalDomainmodel.g:1517:2: iv_ruleRemoveFromEnvironment= ruleRemoveFromEnvironment EOF
            {
             newCompositeNode(grammarAccess.getRemoveFromEnvironmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRemoveFromEnvironment=ruleRemoveFromEnvironment();

            state._fsp--;

             current =iv_ruleRemoveFromEnvironment; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleRemoveFromEnvironment"


    // $ANTLR start "ruleRemoveFromEnvironment"
    // InternalDomainmodel.g:1523:1: ruleRemoveFromEnvironment returns [EObject current=null] : (otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) ) ) ;
    public final EObject ruleRemoveFromEnvironment() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1529:2: ( (otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) ) ) )
            // InternalDomainmodel.g:1530:2: (otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) ) )
            {
            // InternalDomainmodel.g:1530:2: (otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) ) )
            // InternalDomainmodel.g:1531:3: otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,55,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getRemoveFromEnvironmentAccess().getRemoveKeyword_0());
            		
            // InternalDomainmodel.g:1535:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:1536:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:1536:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:1537:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRemoveFromEnvironmentRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_30); 

            					newLeafNode(otherlv_1, grammarAccess.getRemoveFromEnvironmentAccess().getElementElementCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,46,FOLLOW_11); 

            			newLeafNode(otherlv_2, grammarAccess.getRemoveFromEnvironmentAccess().getFromKeyword_2());
            		
            // InternalDomainmodel.g:1552:3: ( (otherlv_3= RULE_ID ) )
            // InternalDomainmodel.g:1553:4: (otherlv_3= RULE_ID )
            {
            // InternalDomainmodel.g:1553:4: (otherlv_3= RULE_ID )
            // InternalDomainmodel.g:1554:5: otherlv_3= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRemoveFromEnvironmentRule());
            					}
            				
            otherlv_3=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_3, grammarAccess.getRemoveFromEnvironmentAccess().getEnvironmentCreateEnvironmentCrossReference_3_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleRemoveFromEnvironment"


    // $ANTLR start "entryRuleSetDroneStart"
    // InternalDomainmodel.g:1569:1: entryRuleSetDroneStart returns [EObject current=null] : iv_ruleSetDroneStart= ruleSetDroneStart EOF ;
    public final EObject entryRuleSetDroneStart() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSetDroneStart = null;


        try {
            // InternalDomainmodel.g:1569:54: (iv_ruleSetDroneStart= ruleSetDroneStart EOF )
            // InternalDomainmodel.g:1570:2: iv_ruleSetDroneStart= ruleSetDroneStart EOF
            {
             newCompositeNode(grammarAccess.getSetDroneStartRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSetDroneStart=ruleSetDroneStart();

            state._fsp--;

             current =iv_ruleSetDroneStart; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSetDroneStart"


    // $ANTLR start "ruleSetDroneStart"
    // InternalDomainmodel.g:1576:1: ruleSetDroneStart returns [EObject current=null] : (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' ) ;
    public final EObject ruleSetDroneStart() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_x_5_0=null;
        Token otherlv_6=null;
        Token lv_y_7_0=null;
        Token otherlv_8=null;
        Token lv_z_9_0=null;
        Token otherlv_10=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1582:2: ( (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' ) )
            // InternalDomainmodel.g:1583:2: (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' )
            {
            // InternalDomainmodel.g:1583:2: (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' )
            // InternalDomainmodel.g:1584:3: otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')'
            {
            otherlv_0=(Token)match(input,56,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getSetDroneStartAccess().getSetKeyword_0());
            		
            // InternalDomainmodel.g:1588:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:1589:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:1589:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:1590:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneStartRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_38); 

            					newLeafNode(otherlv_1, grammarAccess.getSetDroneStartAccess().getDroneCreateDroneCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,57,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getSetDroneStartAccess().getStartKeyword_2());
            		
            otherlv_3=(Token)match(input,11,FOLLOW_39); 

            			newLeafNode(otherlv_3, grammarAccess.getSetDroneStartAccess().getLeftParenthesisKeyword_3());
            		
            otherlv_4=(Token)match(input,58,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getSetDroneStartAccess().getXKeyword_4());
            		
            // InternalDomainmodel.g:1613:3: ( (lv_x_5_0= RULE_INT ) )
            // InternalDomainmodel.g:1614:4: (lv_x_5_0= RULE_INT )
            {
            // InternalDomainmodel.g:1614:4: (lv_x_5_0= RULE_INT )
            // InternalDomainmodel.g:1615:5: lv_x_5_0= RULE_INT
            {
            lv_x_5_0=(Token)match(input,RULE_INT,FOLLOW_40); 

            					newLeafNode(lv_x_5_0, grammarAccess.getSetDroneStartAccess().getXINTTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneStartRule());
            					}
            					setWithLastConsumed(
            						current,
            						"x",
            						lv_x_5_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_6=(Token)match(input,59,FOLLOW_7); 

            			newLeafNode(otherlv_6, grammarAccess.getSetDroneStartAccess().getYKeyword_6());
            		
            // InternalDomainmodel.g:1635:3: ( (lv_y_7_0= RULE_INT ) )
            // InternalDomainmodel.g:1636:4: (lv_y_7_0= RULE_INT )
            {
            // InternalDomainmodel.g:1636:4: (lv_y_7_0= RULE_INT )
            // InternalDomainmodel.g:1637:5: lv_y_7_0= RULE_INT
            {
            lv_y_7_0=(Token)match(input,RULE_INT,FOLLOW_41); 

            					newLeafNode(lv_y_7_0, grammarAccess.getSetDroneStartAccess().getYINTTerminalRuleCall_7_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneStartRule());
            					}
            					setWithLastConsumed(
            						current,
            						"y",
            						lv_y_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_8=(Token)match(input,60,FOLLOW_7); 

            			newLeafNode(otherlv_8, grammarAccess.getSetDroneStartAccess().getZKeyword_8());
            		
            // InternalDomainmodel.g:1657:3: ( (lv_z_9_0= RULE_INT ) )
            // InternalDomainmodel.g:1658:4: (lv_z_9_0= RULE_INT )
            {
            // InternalDomainmodel.g:1658:4: (lv_z_9_0= RULE_INT )
            // InternalDomainmodel.g:1659:5: lv_z_9_0= RULE_INT
            {
            lv_z_9_0=(Token)match(input,RULE_INT,FOLLOW_5); 

            					newLeafNode(lv_z_9_0, grammarAccess.getSetDroneStartAccess().getZINTTerminalRuleCall_9_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneStartRule());
            					}
            					setWithLastConsumed(
            						current,
            						"z",
            						lv_z_9_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_10=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_10, grammarAccess.getSetDroneStartAccess().getRightParenthesisKeyword_10());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSetDroneStart"


    // $ANTLR start "entryRuleSetDroneEnd"
    // InternalDomainmodel.g:1683:1: entryRuleSetDroneEnd returns [EObject current=null] : iv_ruleSetDroneEnd= ruleSetDroneEnd EOF ;
    public final EObject entryRuleSetDroneEnd() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSetDroneEnd = null;


        try {
            // InternalDomainmodel.g:1683:52: (iv_ruleSetDroneEnd= ruleSetDroneEnd EOF )
            // InternalDomainmodel.g:1684:2: iv_ruleSetDroneEnd= ruleSetDroneEnd EOF
            {
             newCompositeNode(grammarAccess.getSetDroneEndRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSetDroneEnd=ruleSetDroneEnd();

            state._fsp--;

             current =iv_ruleSetDroneEnd; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSetDroneEnd"


    // $ANTLR start "ruleSetDroneEnd"
    // InternalDomainmodel.g:1690:1: ruleSetDroneEnd returns [EObject current=null] : (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' ) ;
    public final EObject ruleSetDroneEnd() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token lv_x_5_0=null;
        Token otherlv_6=null;
        Token lv_y_7_0=null;
        Token otherlv_8=null;
        Token lv_z_9_0=null;
        Token otherlv_10=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1696:2: ( (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' ) )
            // InternalDomainmodel.g:1697:2: (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' )
            {
            // InternalDomainmodel.g:1697:2: (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' )
            // InternalDomainmodel.g:1698:3: otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')'
            {
            otherlv_0=(Token)match(input,56,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getSetDroneEndAccess().getSetKeyword_0());
            		
            // InternalDomainmodel.g:1702:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:1703:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:1703:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:1704:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneEndRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_42); 

            					newLeafNode(otherlv_1, grammarAccess.getSetDroneEndAccess().getDroneCreateDroneCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,61,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getSetDroneEndAccess().getEndKeyword_2());
            		
            otherlv_3=(Token)match(input,11,FOLLOW_39); 

            			newLeafNode(otherlv_3, grammarAccess.getSetDroneEndAccess().getLeftParenthesisKeyword_3());
            		
            otherlv_4=(Token)match(input,58,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getSetDroneEndAccess().getXKeyword_4());
            		
            // InternalDomainmodel.g:1727:3: ( (lv_x_5_0= RULE_INT ) )
            // InternalDomainmodel.g:1728:4: (lv_x_5_0= RULE_INT )
            {
            // InternalDomainmodel.g:1728:4: (lv_x_5_0= RULE_INT )
            // InternalDomainmodel.g:1729:5: lv_x_5_0= RULE_INT
            {
            lv_x_5_0=(Token)match(input,RULE_INT,FOLLOW_40); 

            					newLeafNode(lv_x_5_0, grammarAccess.getSetDroneEndAccess().getXINTTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneEndRule());
            					}
            					setWithLastConsumed(
            						current,
            						"x",
            						lv_x_5_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_6=(Token)match(input,59,FOLLOW_7); 

            			newLeafNode(otherlv_6, grammarAccess.getSetDroneEndAccess().getYKeyword_6());
            		
            // InternalDomainmodel.g:1749:3: ( (lv_y_7_0= RULE_INT ) )
            // InternalDomainmodel.g:1750:4: (lv_y_7_0= RULE_INT )
            {
            // InternalDomainmodel.g:1750:4: (lv_y_7_0= RULE_INT )
            // InternalDomainmodel.g:1751:5: lv_y_7_0= RULE_INT
            {
            lv_y_7_0=(Token)match(input,RULE_INT,FOLLOW_41); 

            					newLeafNode(lv_y_7_0, grammarAccess.getSetDroneEndAccess().getYINTTerminalRuleCall_7_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneEndRule());
            					}
            					setWithLastConsumed(
            						current,
            						"y",
            						lv_y_7_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_8=(Token)match(input,60,FOLLOW_7); 

            			newLeafNode(otherlv_8, grammarAccess.getSetDroneEndAccess().getZKeyword_8());
            		
            // InternalDomainmodel.g:1771:3: ( (lv_z_9_0= RULE_INT ) )
            // InternalDomainmodel.g:1772:4: (lv_z_9_0= RULE_INT )
            {
            // InternalDomainmodel.g:1772:4: (lv_z_9_0= RULE_INT )
            // InternalDomainmodel.g:1773:5: lv_z_9_0= RULE_INT
            {
            lv_z_9_0=(Token)match(input,RULE_INT,FOLLOW_5); 

            					newLeafNode(lv_z_9_0, grammarAccess.getSetDroneEndAccess().getZINTTerminalRuleCall_9_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneEndRule());
            					}
            					setWithLastConsumed(
            						current,
            						"z",
            						lv_z_9_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_10=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_10, grammarAccess.getSetDroneEndAccess().getRightParenthesisKeyword_10());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSetDroneEnd"


    // $ANTLR start "entryRuleCreateManeuver"
    // InternalDomainmodel.g:1797:1: entryRuleCreateManeuver returns [EObject current=null] : iv_ruleCreateManeuver= ruleCreateManeuver EOF ;
    public final EObject entryRuleCreateManeuver() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateManeuver = null;


        try {
            // InternalDomainmodel.g:1797:55: (iv_ruleCreateManeuver= ruleCreateManeuver EOF )
            // InternalDomainmodel.g:1798:2: iv_ruleCreateManeuver= ruleCreateManeuver EOF
            {
             newCompositeNode(grammarAccess.getCreateManeuverRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCreateManeuver=ruleCreateManeuver();

            state._fsp--;

             current =iv_ruleCreateManeuver; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCreateManeuver"


    // $ANTLR start "ruleCreateManeuver"
    // InternalDomainmodel.g:1804:1: ruleCreateManeuver returns [EObject current=null] : (otherlv_0= 'create maneuver' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_moves_3_0= ruleMoveCommand ) )+ otherlv_4= ')' ) ;
    public final EObject ruleCreateManeuver() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_moves_3_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:1810:2: ( (otherlv_0= 'create maneuver' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_moves_3_0= ruleMoveCommand ) )+ otherlv_4= ')' ) )
            // InternalDomainmodel.g:1811:2: (otherlv_0= 'create maneuver' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_moves_3_0= ruleMoveCommand ) )+ otherlv_4= ')' )
            {
            // InternalDomainmodel.g:1811:2: (otherlv_0= 'create maneuver' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_moves_3_0= ruleMoveCommand ) )+ otherlv_4= ')' )
            // InternalDomainmodel.g:1812:3: otherlv_0= 'create maneuver' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_moves_3_0= ruleMoveCommand ) )+ otherlv_4= ')'
            {
            otherlv_0=(Token)match(input,62,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateManeuverAccess().getCreateManeuverKeyword_0());
            		
            // InternalDomainmodel.g:1816:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:1817:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:1817:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:1818:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_12); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCreateManeuverAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateManeuverRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,11,FOLLOW_43); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateManeuverAccess().getLeftParenthesisKeyword_2());
            		
            // InternalDomainmodel.g:1838:3: ( (lv_moves_3_0= ruleMoveCommand ) )+
            int cnt14=0;
            loop14:
            do {
                int alt14=2;
                int LA14_0 = input.LA(1);

                if ( (LA14_0==31) ) {
                    alt14=1;
                }


                switch (alt14) {
            	case 1 :
            	    // InternalDomainmodel.g:1839:4: (lv_moves_3_0= ruleMoveCommand )
            	    {
            	    // InternalDomainmodel.g:1839:4: (lv_moves_3_0= ruleMoveCommand )
            	    // InternalDomainmodel.g:1840:5: lv_moves_3_0= ruleMoveCommand
            	    {

            	    					newCompositeNode(grammarAccess.getCreateManeuverAccess().getMovesMoveCommandParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_24);
            	    lv_moves_3_0=ruleMoveCommand();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCreateManeuverRule());
            	    					}
            	    					add(
            	    						current,
            	    						"moves",
            	    						lv_moves_3_0,
            	    						"mde.coursework.group_ad.Domainmodel.MoveCommand");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt14 >= 1 ) break loop14;
                        EarlyExitException eee =
                            new EarlyExitException(14, input);
                        throw eee;
                }
                cnt14++;
            } while (true);

            otherlv_4=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getCreateManeuverAccess().getRightParenthesisKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCreateManeuver"

    // Delegated rules


    protected DFA2 dfa2 = new DFA2(this);
    static final String dfa_1s = "\17\uffff";
    static final String dfa_2s = "\1\21\6\uffff\1\5\4\uffff\1\71\2\uffff";
    static final String dfa_3s = "\1\76\6\uffff\1\5\4\uffff\1\75\2\uffff";
    static final String dfa_4s = "\1\uffff\1\1\1\2\1\3\1\4\1\5\1\6\1\uffff\1\11\1\12\1\13\1\14\1\uffff\1\10\1\7";
    static final String dfa_5s = "\17\uffff}>";
    static final String[] dfa_6s = {
            "\1\1\3\uffff\1\10\2\uffff\1\2\6\uffff\1\11\12\uffff\1\13\2\uffff\1\3\1\uffff\1\4\5\uffff\1\5\1\uffff\1\6\1\7\5\uffff\1\12",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\14",
            "",
            "",
            "",
            "",
            "\1\16\3\uffff\1\15",
            "",
            ""
    };

    static final short[] dfa_1 = DFA.unpackEncodedString(dfa_1s);
    static final char[] dfa_2 = DFA.unpackEncodedStringToUnsignedChars(dfa_2s);
    static final char[] dfa_3 = DFA.unpackEncodedStringToUnsignedChars(dfa_3s);
    static final short[] dfa_4 = DFA.unpackEncodedString(dfa_4s);
    static final short[] dfa_5 = DFA.unpackEncodedString(dfa_5s);
    static final short[][] dfa_6 = unpackEncodedStringArray(dfa_6s);

    class DFA2 extends DFA {

        public DFA2(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 2;
            this.eot = dfa_1;
            this.eof = dfa_1;
            this.min = dfa_2;
            this.max = dfa_3;
            this.accept = dfa_4;
            this.special = dfa_5;
            this.transition = dfa_6;
        }
        public String getDescription() {
            return "114:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd | this_CreatePayload_8= ruleCreatePayload | this_MoveCommand_9= ruleMoveCommand | this_CreateManeuver_10= ruleCreateManeuver | this_ConfigCommand_11= ruleConfigCommand )";
        }
    }
 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x41A0A40081220002L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000002010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000010002L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000000012L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000000800L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x00000000C0001000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000080001000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000003F00000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000180000000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x000000C000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000030000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000001800L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000400000000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0001000000000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x0002000000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0004000000000000L});
    public static final BitSet FOLLOW_35 = new BitSet(new long[]{0x0008000000000000L});
    public static final BitSet FOLLOW_36 = new BitSet(new long[]{0x0010000000000000L});
    public static final BitSet FOLLOW_37 = new BitSet(new long[]{0x0040000000000000L});
    public static final BitSet FOLLOW_38 = new BitSet(new long[]{0x0200000000000000L});
    public static final BitSet FOLLOW_39 = new BitSet(new long[]{0x0400000000000000L});
    public static final BitSet FOLLOW_40 = new BitSet(new long[]{0x0800000000000000L});
    public static final BitSet FOLLOW_41 = new BitSet(new long[]{0x1000000000000000L});
    public static final BitSet FOLLOW_42 = new BitSet(new long[]{0x2000000000000000L});
    public static final BitSet FOLLOW_43 = new BitSet(new long[]{0x0000000080000000L});

}