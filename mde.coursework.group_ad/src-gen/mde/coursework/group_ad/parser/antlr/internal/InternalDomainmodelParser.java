package mde.coursework.group_ad.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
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
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'('", "')'", "'create map'", "'area ='", "'create payload'", "'mass ='", "'create drone'", "'name ='", "'speed ='", "'energy ='", "'start ='", "'end ='", "'payload ='", "'config setup'", "'create obstacle'", "'from'", "'run environment'", "'map'", "'='", "'obstacles'", "'['", "','", "']'", "'drones'", "'stats'", "'print stats for drones'", "'true'", "'false'", "'.'", "'automatic'", "'manual'"
    };
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__37=37;
    public static final int T__16=16;
    public static final int T__38=38;
    public static final int T__17=17;
    public static final int T__39=39;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__33=33;
    public static final int T__12=12;
    public static final int T__34=34;
    public static final int T__13=13;
    public static final int T__35=35;
    public static final int T__14=14;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_ID=5;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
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
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__20=20;
    public static final int T__21=21;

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
        	return "DroneProgram";
       	}

       	@Override
       	protected DomainmodelGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleDroneProgram"
    // InternalDomainmodel.g:65:1: entryRuleDroneProgram returns [EObject current=null] : iv_ruleDroneProgram= ruleDroneProgram EOF ;
    public final EObject entryRuleDroneProgram() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDroneProgram = null;


        try {
            // InternalDomainmodel.g:65:53: (iv_ruleDroneProgram= ruleDroneProgram EOF )
            // InternalDomainmodel.g:66:2: iv_ruleDroneProgram= ruleDroneProgram EOF
            {
             newCompositeNode(grammarAccess.getDroneProgramRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleDroneProgram=ruleDroneProgram();

            state._fsp--;

             current =iv_ruleDroneProgram; 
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
    // $ANTLR end "entryRuleDroneProgram"


    // $ANTLR start "ruleDroneProgram"
    // InternalDomainmodel.g:72:1: ruleDroneProgram returns [EObject current=null] : ( (lv_elements_0_0= ruleElement ) )* ;
    public final EObject ruleDroneProgram() throws RecognitionException {
        EObject current = null;

        EObject lv_elements_0_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:78:2: ( ( (lv_elements_0_0= ruleElement ) )* )
            // InternalDomainmodel.g:79:2: ( (lv_elements_0_0= ruleElement ) )*
            {
            // InternalDomainmodel.g:79:2: ( (lv_elements_0_0= ruleElement ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( ((LA1_0>=12 && LA1_0<=13)||LA1_0==15||LA1_0==17||(LA1_0>=24 && LA1_0<=25)||LA1_0==27||LA1_0==30||(LA1_0>=34 && LA1_0<=36)) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalDomainmodel.g:80:3: (lv_elements_0_0= ruleElement )
            	    {
            	    // InternalDomainmodel.g:80:3: (lv_elements_0_0= ruleElement )
            	    // InternalDomainmodel.g:81:4: lv_elements_0_0= ruleElement
            	    {

            	    				newCompositeNode(grammarAccess.getDroneProgramAccess().getElementsElementParserRuleCall_0());
            	    			
            	    pushFollow(FOLLOW_3);
            	    lv_elements_0_0=ruleElement();

            	    state._fsp--;


            	    				if (current==null) {
            	    					current = createModelElementForParent(grammarAccess.getDroneProgramRule());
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
    // $ANTLR end "ruleDroneProgram"


    // $ANTLR start "entryRuleElement"
    // InternalDomainmodel.g:101:1: entryRuleElement returns [EObject current=null] : iv_ruleElement= ruleElement EOF ;
    public final EObject entryRuleElement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleElement = null;


        try {
            // InternalDomainmodel.g:101:48: (iv_ruleElement= ruleElement EOF )
            // InternalDomainmodel.g:102:2: iv_ruleElement= ruleElement EOF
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
    // InternalDomainmodel.g:108:1: ruleElement returns [EObject current=null] : (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_BuildEnvironment_3= ruleBuildEnvironment | this_CreatePayload_4= ruleCreatePayload | this_ConfigCommand_5= ruleConfigCommand | this_PrintStatsCommand_6= rulePrintStatsCommand ) ;
    public final EObject ruleElement() throws RecognitionException {
        EObject current = null;

        EObject this_CreateMap_0 = null;

        EObject this_CreateDrone_1 = null;

        EObject this_CreateObstacle_2 = null;

        EObject this_BuildEnvironment_3 = null;

        EObject this_CreatePayload_4 = null;

        EObject this_ConfigCommand_5 = null;

        EObject this_PrintStatsCommand_6 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:114:2: ( (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_BuildEnvironment_3= ruleBuildEnvironment | this_CreatePayload_4= ruleCreatePayload | this_ConfigCommand_5= ruleConfigCommand | this_PrintStatsCommand_6= rulePrintStatsCommand ) )
            // InternalDomainmodel.g:115:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_BuildEnvironment_3= ruleBuildEnvironment | this_CreatePayload_4= ruleCreatePayload | this_ConfigCommand_5= ruleConfigCommand | this_PrintStatsCommand_6= rulePrintStatsCommand )
            {
            // InternalDomainmodel.g:115:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_BuildEnvironment_3= ruleBuildEnvironment | this_CreatePayload_4= ruleCreatePayload | this_ConfigCommand_5= ruleConfigCommand | this_PrintStatsCommand_6= rulePrintStatsCommand )
            int alt2=7;
            switch ( input.LA(1) ) {
            case 13:
                {
                alt2=1;
                }
                break;
            case 17:
                {
                alt2=2;
                }
                break;
            case 25:
                {
                alt2=3;
                }
                break;
            case 12:
            case 27:
            case 30:
            case 34:
            case 35:
                {
                alt2=4;
                }
                break;
            case 15:
                {
                alt2=5;
                }
                break;
            case 24:
                {
                alt2=6;
                }
                break;
            case 36:
                {
                alt2=7;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalDomainmodel.g:116:3: this_CreateMap_0= ruleCreateMap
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
                    // InternalDomainmodel.g:125:3: this_CreateDrone_1= ruleCreateDrone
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
                    // InternalDomainmodel.g:134:3: this_CreateObstacle_2= ruleCreateObstacle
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
                    // InternalDomainmodel.g:143:3: this_BuildEnvironment_3= ruleBuildEnvironment
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getBuildEnvironmentParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_BuildEnvironment_3=ruleBuildEnvironment();

                    state._fsp--;


                    			current = this_BuildEnvironment_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalDomainmodel.g:152:3: this_CreatePayload_4= ruleCreatePayload
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCreatePayloadParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_CreatePayload_4=ruleCreatePayload();

                    state._fsp--;


                    			current = this_CreatePayload_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalDomainmodel.g:161:3: this_ConfigCommand_5= ruleConfigCommand
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getConfigCommandParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_ConfigCommand_5=ruleConfigCommand();

                    state._fsp--;


                    			current = this_ConfigCommand_5;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 7 :
                    // InternalDomainmodel.g:170:3: this_PrintStatsCommand_6= rulePrintStatsCommand
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getPrintStatsCommandParserRuleCall_6());
                    		
                    pushFollow(FOLLOW_2);
                    this_PrintStatsCommand_6=rulePrintStatsCommand();

                    state._fsp--;


                    			current = this_PrintStatsCommand_6;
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
    // InternalDomainmodel.g:182:1: entryRuleCoordinates returns [EObject current=null] : iv_ruleCoordinates= ruleCoordinates EOF ;
    public final EObject entryRuleCoordinates() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCoordinates = null;


        try {
            // InternalDomainmodel.g:182:52: (iv_ruleCoordinates= ruleCoordinates EOF )
            // InternalDomainmodel.g:183:2: iv_ruleCoordinates= ruleCoordinates EOF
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
    // InternalDomainmodel.g:189:1: ruleCoordinates returns [EObject current=null] : (this_Coordinates2D_0= ruleCoordinates2D | this_Coordinates3D_1= ruleCoordinates3D ) ;
    public final EObject ruleCoordinates() throws RecognitionException {
        EObject current = null;

        EObject this_Coordinates2D_0 = null;

        EObject this_Coordinates3D_1 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:195:2: ( (this_Coordinates2D_0= ruleCoordinates2D | this_Coordinates3D_1= ruleCoordinates3D ) )
            // InternalDomainmodel.g:196:2: (this_Coordinates2D_0= ruleCoordinates2D | this_Coordinates3D_1= ruleCoordinates3D )
            {
            // InternalDomainmodel.g:196:2: (this_Coordinates2D_0= ruleCoordinates2D | this_Coordinates3D_1= ruleCoordinates3D )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==11) ) {
                int LA3_1 = input.LA(2);

                if ( (LA3_1==RULE_INT) ) {
                    int LA3_2 = input.LA(3);

                    if ( (LA3_2==RULE_INT) ) {
                        int LA3_3 = input.LA(4);

                        if ( (LA3_3==RULE_INT) ) {
                            alt3=2;
                        }
                        else if ( (LA3_3==12) ) {
                            alt3=1;
                        }
                        else {
                            NoViableAltException nvae =
                                new NoViableAltException("", 3, 3, input);

                            throw nvae;
                        }
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 3, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 3, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalDomainmodel.g:197:3: this_Coordinates2D_0= ruleCoordinates2D
                    {

                    			newCompositeNode(grammarAccess.getCoordinatesAccess().getCoordinates2DParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_Coordinates2D_0=ruleCoordinates2D();

                    state._fsp--;


                    			current = this_Coordinates2D_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:206:3: this_Coordinates3D_1= ruleCoordinates3D
                    {

                    			newCompositeNode(grammarAccess.getCoordinatesAccess().getCoordinates3DParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_Coordinates3D_1=ruleCoordinates3D();

                    state._fsp--;


                    			current = this_Coordinates3D_1;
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
    // $ANTLR end "ruleCoordinates"


    // $ANTLR start "entryRuleCoordinates2D"
    // InternalDomainmodel.g:218:1: entryRuleCoordinates2D returns [EObject current=null] : iv_ruleCoordinates2D= ruleCoordinates2D EOF ;
    public final EObject entryRuleCoordinates2D() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCoordinates2D = null;


        try {
            // InternalDomainmodel.g:218:54: (iv_ruleCoordinates2D= ruleCoordinates2D EOF )
            // InternalDomainmodel.g:219:2: iv_ruleCoordinates2D= ruleCoordinates2D EOF
            {
             newCompositeNode(grammarAccess.getCoordinates2DRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCoordinates2D=ruleCoordinates2D();

            state._fsp--;

             current =iv_ruleCoordinates2D; 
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
    // $ANTLR end "entryRuleCoordinates2D"


    // $ANTLR start "ruleCoordinates2D"
    // InternalDomainmodel.g:225:1: ruleCoordinates2D returns [EObject current=null] : (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')' ) ;
    public final EObject ruleCoordinates2D() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_x_1_0=null;
        Token lv_y_2_0=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:231:2: ( (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')' ) )
            // InternalDomainmodel.g:232:2: (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')' )
            {
            // InternalDomainmodel.g:232:2: (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')' )
            // InternalDomainmodel.g:233:3: otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCoordinates2DAccess().getLeftParenthesisKeyword_0());
            		
            // InternalDomainmodel.g:237:3: ( (lv_x_1_0= RULE_INT ) )
            // InternalDomainmodel.g:238:4: (lv_x_1_0= RULE_INT )
            {
            // InternalDomainmodel.g:238:4: (lv_x_1_0= RULE_INT )
            // InternalDomainmodel.g:239:5: lv_x_1_0= RULE_INT
            {
            lv_x_1_0=(Token)match(input,RULE_INT,FOLLOW_4); 

            					newLeafNode(lv_x_1_0, grammarAccess.getCoordinates2DAccess().getXINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCoordinates2DRule());
            					}
            					setWithLastConsumed(
            						current,
            						"x",
            						lv_x_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalDomainmodel.g:255:3: ( (lv_y_2_0= RULE_INT ) )
            // InternalDomainmodel.g:256:4: (lv_y_2_0= RULE_INT )
            {
            // InternalDomainmodel.g:256:4: (lv_y_2_0= RULE_INT )
            // InternalDomainmodel.g:257:5: lv_y_2_0= RULE_INT
            {
            lv_y_2_0=(Token)match(input,RULE_INT,FOLLOW_5); 

            					newLeafNode(lv_y_2_0, grammarAccess.getCoordinates2DAccess().getYINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCoordinates2DRule());
            					}
            					setWithLastConsumed(
            						current,
            						"y",
            						lv_y_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getCoordinates2DAccess().getRightParenthesisKeyword_3());
            		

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
    // $ANTLR end "ruleCoordinates2D"


    // $ANTLR start "entryRuleCoordinates3D"
    // InternalDomainmodel.g:281:1: entryRuleCoordinates3D returns [EObject current=null] : iv_ruleCoordinates3D= ruleCoordinates3D EOF ;
    public final EObject entryRuleCoordinates3D() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCoordinates3D = null;


        try {
            // InternalDomainmodel.g:281:54: (iv_ruleCoordinates3D= ruleCoordinates3D EOF )
            // InternalDomainmodel.g:282:2: iv_ruleCoordinates3D= ruleCoordinates3D EOF
            {
             newCompositeNode(grammarAccess.getCoordinates3DRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCoordinates3D=ruleCoordinates3D();

            state._fsp--;

             current =iv_ruleCoordinates3D; 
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
    // $ANTLR end "entryRuleCoordinates3D"


    // $ANTLR start "ruleCoordinates3D"
    // InternalDomainmodel.g:288:1: ruleCoordinates3D returns [EObject current=null] : (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')' ) ;
    public final EObject ruleCoordinates3D() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_x_1_0=null;
        Token lv_y_2_0=null;
        Token lv_z_3_0=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:294:2: ( (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')' ) )
            // InternalDomainmodel.g:295:2: (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')' )
            {
            // InternalDomainmodel.g:295:2: (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')' )
            // InternalDomainmodel.g:296:3: otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCoordinates3DAccess().getLeftParenthesisKeyword_0());
            		
            // InternalDomainmodel.g:300:3: ( (lv_x_1_0= RULE_INT ) )
            // InternalDomainmodel.g:301:4: (lv_x_1_0= RULE_INT )
            {
            // InternalDomainmodel.g:301:4: (lv_x_1_0= RULE_INT )
            // InternalDomainmodel.g:302:5: lv_x_1_0= RULE_INT
            {
            lv_x_1_0=(Token)match(input,RULE_INT,FOLLOW_4); 

            					newLeafNode(lv_x_1_0, grammarAccess.getCoordinates3DAccess().getXINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCoordinates3DRule());
            					}
            					setWithLastConsumed(
            						current,
            						"x",
            						lv_x_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalDomainmodel.g:318:3: ( (lv_y_2_0= RULE_INT ) )
            // InternalDomainmodel.g:319:4: (lv_y_2_0= RULE_INT )
            {
            // InternalDomainmodel.g:319:4: (lv_y_2_0= RULE_INT )
            // InternalDomainmodel.g:320:5: lv_y_2_0= RULE_INT
            {
            lv_y_2_0=(Token)match(input,RULE_INT,FOLLOW_4); 

            					newLeafNode(lv_y_2_0, grammarAccess.getCoordinates3DAccess().getYINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCoordinates3DRule());
            					}
            					setWithLastConsumed(
            						current,
            						"y",
            						lv_y_2_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalDomainmodel.g:336:3: ( (lv_z_3_0= RULE_INT ) )
            // InternalDomainmodel.g:337:4: (lv_z_3_0= RULE_INT )
            {
            // InternalDomainmodel.g:337:4: (lv_z_3_0= RULE_INT )
            // InternalDomainmodel.g:338:5: lv_z_3_0= RULE_INT
            {
            lv_z_3_0=(Token)match(input,RULE_INT,FOLLOW_5); 

            					newLeafNode(lv_z_3_0, grammarAccess.getCoordinates3DAccess().getZINTTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCoordinates3DRule());
            					}
            					setWithLastConsumed(
            						current,
            						"z",
            						lv_z_3_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_4=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getCoordinates3DAccess().getRightParenthesisKeyword_4());
            		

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
    // $ANTLR end "ruleCoordinates3D"


    // $ANTLR start "entryRuleCreateMap"
    // InternalDomainmodel.g:362:1: entryRuleCreateMap returns [EObject current=null] : iv_ruleCreateMap= ruleCreateMap EOF ;
    public final EObject entryRuleCreateMap() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateMap = null;


        try {
            // InternalDomainmodel.g:362:50: (iv_ruleCreateMap= ruleCreateMap EOF )
            // InternalDomainmodel.g:363:2: iv_ruleCreateMap= ruleCreateMap EOF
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
    // InternalDomainmodel.g:369:1: ruleCreateMap returns [EObject current=null] : (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')' ) ;
    public final EObject ruleCreateMap() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        EObject lv_area_4_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:375:2: ( (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')' ) )
            // InternalDomainmodel.g:376:2: (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')' )
            {
            // InternalDomainmodel.g:376:2: (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')' )
            // InternalDomainmodel.g:377:3: otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,13,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateMapAccess().getCreateMapKeyword_0());
            		
            // InternalDomainmodel.g:381:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:382:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:382:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:383:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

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

            otherlv_2=(Token)match(input,11,FOLLOW_8); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateMapAccess().getLeftParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,14,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getCreateMapAccess().getAreaKeyword_3());
            		
            // InternalDomainmodel.g:407:3: ( (lv_area_4_0= ruleCoordinates ) )
            // InternalDomainmodel.g:408:4: (lv_area_4_0= ruleCoordinates )
            {
            // InternalDomainmodel.g:408:4: (lv_area_4_0= ruleCoordinates )
            // InternalDomainmodel.g:409:5: lv_area_4_0= ruleCoordinates
            {

            					newCompositeNode(grammarAccess.getCreateMapAccess().getAreaCoordinatesParserRuleCall_4_0());
            				
            pushFollow(FOLLOW_5);
            lv_area_4_0=ruleCoordinates();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCreateMapRule());
            					}
            					set(
            						current,
            						"area",
            						lv_area_4_0,
            						"mde.coursework.group_ad.Domainmodel.Coordinates");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_5=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getCreateMapAccess().getRightParenthesisKeyword_5());
            		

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
    // InternalDomainmodel.g:434:1: entryRuleCreatePayload returns [EObject current=null] : iv_ruleCreatePayload= ruleCreatePayload EOF ;
    public final EObject entryRuleCreatePayload() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreatePayload = null;


        try {
            // InternalDomainmodel.g:434:54: (iv_ruleCreatePayload= ruleCreatePayload EOF )
            // InternalDomainmodel.g:435:2: iv_ruleCreatePayload= ruleCreatePayload EOF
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
    // InternalDomainmodel.g:441:1: ruleCreatePayload returns [EObject current=null] : (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')' ) ;
    public final EObject ruleCreatePayload() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        AntlrDatatypeRuleToken lv_mass_4_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:447:2: ( (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')' ) )
            // InternalDomainmodel.g:448:2: (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')' )
            {
            // InternalDomainmodel.g:448:2: (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')' )
            // InternalDomainmodel.g:449:3: otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,15,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getCreatePayloadAccess().getCreatePayloadKeyword_0());
            		
            // InternalDomainmodel.g:453:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:454:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:454:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:455:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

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

            otherlv_2=(Token)match(input,11,FOLLOW_9); 

            			newLeafNode(otherlv_2, grammarAccess.getCreatePayloadAccess().getLeftParenthesisKeyword_2());
            		
            // InternalDomainmodel.g:475:3: (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==16) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalDomainmodel.g:476:4: otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) )
                    {
                    otherlv_3=(Token)match(input,16,FOLLOW_4); 

                    				newLeafNode(otherlv_3, grammarAccess.getCreatePayloadAccess().getMassKeyword_3_0());
                    			
                    // InternalDomainmodel.g:480:4: ( (lv_mass_4_0= ruleFLOAT ) )
                    // InternalDomainmodel.g:481:5: (lv_mass_4_0= ruleFLOAT )
                    {
                    // InternalDomainmodel.g:481:5: (lv_mass_4_0= ruleFLOAT )
                    // InternalDomainmodel.g:482:6: lv_mass_4_0= ruleFLOAT
                    {

                    						newCompositeNode(grammarAccess.getCreatePayloadAccess().getMassFLOATParserRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_5);
                    lv_mass_4_0=ruleFLOAT();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getCreatePayloadRule());
                    						}
                    						set(
                    							current,
                    							"mass",
                    							lv_mass_4_0,
                    							"mde.coursework.group_ad.Domainmodel.FLOAT");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_5=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getCreatePayloadAccess().getRightParenthesisKeyword_4());
            		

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
    // InternalDomainmodel.g:508:1: entryRuleCreateDrone returns [EObject current=null] : iv_ruleCreateDrone= ruleCreateDrone EOF ;
    public final EObject entryRuleCreateDrone() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateDrone = null;


        try {
            // InternalDomainmodel.g:508:52: (iv_ruleCreateDrone= ruleCreateDrone EOF )
            // InternalDomainmodel.g:509:2: iv_ruleCreateDrone= ruleCreateDrone EOF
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
    // InternalDomainmodel.g:515:1: ruleCreateDrone returns [EObject current=null] : (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')' ) ;
    public final EObject ruleCreateDrone() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_droneName_4_0=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Token otherlv_15=null;
        Token otherlv_16=null;
        Token otherlv_17=null;
        AntlrDatatypeRuleToken lv_mass_6_0 = null;

        AntlrDatatypeRuleToken lv_speed_8_0 = null;

        AntlrDatatypeRuleToken lv_energy_10_0 = null;

        EObject lv_start_12_0 = null;

        EObject lv_end_14_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:521:2: ( (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')' ) )
            // InternalDomainmodel.g:522:2: (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')' )
            {
            // InternalDomainmodel.g:522:2: (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')' )
            // InternalDomainmodel.g:523:3: otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')'
            {
            otherlv_0=(Token)match(input,17,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateDroneAccess().getCreateDroneKeyword_0());
            		
            // InternalDomainmodel.g:527:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:528:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:528:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:529:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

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

            otherlv_2=(Token)match(input,11,FOLLOW_10); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateDroneAccess().getLeftParenthesisKeyword_2());
            		
            // InternalDomainmodel.g:549:3: (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==18) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalDomainmodel.g:550:4: otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,18,FOLLOW_11); 

                    				newLeafNode(otherlv_3, grammarAccess.getCreateDroneAccess().getNameKeyword_3_0());
                    			
                    // InternalDomainmodel.g:554:4: ( (lv_droneName_4_0= RULE_STRING ) )
                    // InternalDomainmodel.g:555:5: (lv_droneName_4_0= RULE_STRING )
                    {
                    // InternalDomainmodel.g:555:5: (lv_droneName_4_0= RULE_STRING )
                    // InternalDomainmodel.g:556:6: lv_droneName_4_0= RULE_STRING
                    {
                    lv_droneName_4_0=(Token)match(input,RULE_STRING,FOLLOW_12); 

                    						newLeafNode(lv_droneName_4_0, grammarAccess.getCreateDroneAccess().getDroneNameSTRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCreateDroneRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"droneName",
                    							lv_droneName_4_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDomainmodel.g:573:3: (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==16) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalDomainmodel.g:574:4: otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) )
                    {
                    otherlv_5=(Token)match(input,16,FOLLOW_4); 

                    				newLeafNode(otherlv_5, grammarAccess.getCreateDroneAccess().getMassKeyword_4_0());
                    			
                    // InternalDomainmodel.g:578:4: ( (lv_mass_6_0= ruleFLOAT ) )
                    // InternalDomainmodel.g:579:5: (lv_mass_6_0= ruleFLOAT )
                    {
                    // InternalDomainmodel.g:579:5: (lv_mass_6_0= ruleFLOAT )
                    // InternalDomainmodel.g:580:6: lv_mass_6_0= ruleFLOAT
                    {

                    						newCompositeNode(grammarAccess.getCreateDroneAccess().getMassFLOATParserRuleCall_4_1_0());
                    					
                    pushFollow(FOLLOW_13);
                    lv_mass_6_0=ruleFLOAT();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getCreateDroneRule());
                    						}
                    						set(
                    							current,
                    							"mass",
                    							lv_mass_6_0,
                    							"mde.coursework.group_ad.Domainmodel.FLOAT");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDomainmodel.g:598:3: (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==19) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalDomainmodel.g:599:4: otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) )
                    {
                    otherlv_7=(Token)match(input,19,FOLLOW_4); 

                    				newLeafNode(otherlv_7, grammarAccess.getCreateDroneAccess().getSpeedKeyword_5_0());
                    			
                    // InternalDomainmodel.g:603:4: ( (lv_speed_8_0= ruleFLOAT ) )
                    // InternalDomainmodel.g:604:5: (lv_speed_8_0= ruleFLOAT )
                    {
                    // InternalDomainmodel.g:604:5: (lv_speed_8_0= ruleFLOAT )
                    // InternalDomainmodel.g:605:6: lv_speed_8_0= ruleFLOAT
                    {

                    						newCompositeNode(grammarAccess.getCreateDroneAccess().getSpeedFLOATParserRuleCall_5_1_0());
                    					
                    pushFollow(FOLLOW_14);
                    lv_speed_8_0=ruleFLOAT();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getCreateDroneRule());
                    						}
                    						set(
                    							current,
                    							"speed",
                    							lv_speed_8_0,
                    							"mde.coursework.group_ad.Domainmodel.FLOAT");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDomainmodel.g:623:3: (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==20) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalDomainmodel.g:624:4: otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) )
                    {
                    otherlv_9=(Token)match(input,20,FOLLOW_4); 

                    				newLeafNode(otherlv_9, grammarAccess.getCreateDroneAccess().getEnergyKeyword_6_0());
                    			
                    // InternalDomainmodel.g:628:4: ( (lv_energy_10_0= ruleFLOAT ) )
                    // InternalDomainmodel.g:629:5: (lv_energy_10_0= ruleFLOAT )
                    {
                    // InternalDomainmodel.g:629:5: (lv_energy_10_0= ruleFLOAT )
                    // InternalDomainmodel.g:630:6: lv_energy_10_0= ruleFLOAT
                    {

                    						newCompositeNode(grammarAccess.getCreateDroneAccess().getEnergyFLOATParserRuleCall_6_1_0());
                    					
                    pushFollow(FOLLOW_15);
                    lv_energy_10_0=ruleFLOAT();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getCreateDroneRule());
                    						}
                    						set(
                    							current,
                    							"energy",
                    							lv_energy_10_0,
                    							"mde.coursework.group_ad.Domainmodel.FLOAT");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalDomainmodel.g:648:3: (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==21) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalDomainmodel.g:649:4: otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) )
                    {
                    otherlv_11=(Token)match(input,21,FOLLOW_7); 

                    				newLeafNode(otherlv_11, grammarAccess.getCreateDroneAccess().getStartKeyword_7_0());
                    			
                    // InternalDomainmodel.g:653:4: ( (lv_start_12_0= ruleCoordinates ) )
                    // InternalDomainmodel.g:654:5: (lv_start_12_0= ruleCoordinates )
                    {
                    // InternalDomainmodel.g:654:5: (lv_start_12_0= ruleCoordinates )
                    // InternalDomainmodel.g:655:6: lv_start_12_0= ruleCoordinates
                    {

                    						newCompositeNode(grammarAccess.getCreateDroneAccess().getStartCoordinatesParserRuleCall_7_1_0());
                    					
                    pushFollow(FOLLOW_16);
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


                    }
                    break;

            }

            // InternalDomainmodel.g:673:3: (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==22) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalDomainmodel.g:674:4: otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) )
                    {
                    otherlv_13=(Token)match(input,22,FOLLOW_7); 

                    				newLeafNode(otherlv_13, grammarAccess.getCreateDroneAccess().getEndKeyword_8_0());
                    			
                    // InternalDomainmodel.g:678:4: ( (lv_end_14_0= ruleCoordinates ) )
                    // InternalDomainmodel.g:679:5: (lv_end_14_0= ruleCoordinates )
                    {
                    // InternalDomainmodel.g:679:5: (lv_end_14_0= ruleCoordinates )
                    // InternalDomainmodel.g:680:6: lv_end_14_0= ruleCoordinates
                    {

                    						newCompositeNode(grammarAccess.getCreateDroneAccess().getEndCoordinatesParserRuleCall_8_1_0());
                    					
                    pushFollow(FOLLOW_17);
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


                    }
                    break;

            }

            // InternalDomainmodel.g:698:3: (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==23) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalDomainmodel.g:699:4: otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) )
                    {
                    otherlv_15=(Token)match(input,23,FOLLOW_6); 

                    				newLeafNode(otherlv_15, grammarAccess.getCreateDroneAccess().getPayloadKeyword_9_0());
                    			
                    // InternalDomainmodel.g:703:4: ( (otherlv_16= RULE_ID ) )
                    // InternalDomainmodel.g:704:5: (otherlv_16= RULE_ID )
                    {
                    // InternalDomainmodel.g:704:5: (otherlv_16= RULE_ID )
                    // InternalDomainmodel.g:705:6: otherlv_16= RULE_ID
                    {

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCreateDroneRule());
                    						}
                    					
                    otherlv_16=(Token)match(input,RULE_ID,FOLLOW_5); 

                    						newLeafNode(otherlv_16, grammarAccess.getCreateDroneAccess().getPayloadCreatePayloadCrossReference_9_1_0());
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_17=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_17, grammarAccess.getCreateDroneAccess().getRightParenthesisKeyword_10());
            		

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


    // $ANTLR start "entryRuleConfigCommand"
    // InternalDomainmodel.g:725:1: entryRuleConfigCommand returns [EObject current=null] : iv_ruleConfigCommand= ruleConfigCommand EOF ;
    public final EObject entryRuleConfigCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConfigCommand = null;


        try {
            // InternalDomainmodel.g:725:54: (iv_ruleConfigCommand= ruleConfigCommand EOF )
            // InternalDomainmodel.g:726:2: iv_ruleConfigCommand= ruleConfigCommand EOF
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
    // InternalDomainmodel.g:732:1: ruleConfigCommand returns [EObject current=null] : this_SetupCommand_0= ruleSetupCommand ;
    public final EObject ruleConfigCommand() throws RecognitionException {
        EObject current = null;

        EObject this_SetupCommand_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:738:2: (this_SetupCommand_0= ruleSetupCommand )
            // InternalDomainmodel.g:739:2: this_SetupCommand_0= ruleSetupCommand
            {

            		newCompositeNode(grammarAccess.getConfigCommandAccess().getSetupCommandParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_SetupCommand_0=ruleSetupCommand();

            state._fsp--;


            		current = this_SetupCommand_0;
            		afterParserOrEnumRuleCall();
            	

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


    // $ANTLR start "entryRuleSetupCommand"
    // InternalDomainmodel.g:750:1: entryRuleSetupCommand returns [EObject current=null] : iv_ruleSetupCommand= ruleSetupCommand EOF ;
    public final EObject entryRuleSetupCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSetupCommand = null;


        try {
            // InternalDomainmodel.g:750:53: (iv_ruleSetupCommand= ruleSetupCommand EOF )
            // InternalDomainmodel.g:751:2: iv_ruleSetupCommand= ruleSetupCommand EOF
            {
             newCompositeNode(grammarAccess.getSetupCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSetupCommand=ruleSetupCommand();

            state._fsp--;

             current =iv_ruleSetupCommand; 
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
    // $ANTLR end "entryRuleSetupCommand"


    // $ANTLR start "ruleSetupCommand"
    // InternalDomainmodel.g:757:1: ruleSetupCommand returns [EObject current=null] : (otherlv_0= 'config setup' ( (lv_setupType_1_0= ruleSetupType ) ) ) ;
    public final EObject ruleSetupCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Enumerator lv_setupType_1_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:763:2: ( (otherlv_0= 'config setup' ( (lv_setupType_1_0= ruleSetupType ) ) ) )
            // InternalDomainmodel.g:764:2: (otherlv_0= 'config setup' ( (lv_setupType_1_0= ruleSetupType ) ) )
            {
            // InternalDomainmodel.g:764:2: (otherlv_0= 'config setup' ( (lv_setupType_1_0= ruleSetupType ) ) )
            // InternalDomainmodel.g:765:3: otherlv_0= 'config setup' ( (lv_setupType_1_0= ruleSetupType ) )
            {
            otherlv_0=(Token)match(input,24,FOLLOW_18); 

            			newLeafNode(otherlv_0, grammarAccess.getSetupCommandAccess().getConfigSetupKeyword_0());
            		
            // InternalDomainmodel.g:769:3: ( (lv_setupType_1_0= ruleSetupType ) )
            // InternalDomainmodel.g:770:4: (lv_setupType_1_0= ruleSetupType )
            {
            // InternalDomainmodel.g:770:4: (lv_setupType_1_0= ruleSetupType )
            // InternalDomainmodel.g:771:5: lv_setupType_1_0= ruleSetupType
            {

            					newCompositeNode(grammarAccess.getSetupCommandAccess().getSetupTypeSetupTypeEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_setupType_1_0=ruleSetupType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSetupCommandRule());
            					}
            					set(
            						current,
            						"setupType",
            						lv_setupType_1_0,
            						"mde.coursework.group_ad.Domainmodel.SetupType");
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
    // $ANTLR end "ruleSetupCommand"


    // $ANTLR start "entryRuleCreateObstacle"
    // InternalDomainmodel.g:792:1: entryRuleCreateObstacle returns [EObject current=null] : iv_ruleCreateObstacle= ruleCreateObstacle EOF ;
    public final EObject entryRuleCreateObstacle() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateObstacle = null;


        try {
            // InternalDomainmodel.g:792:55: (iv_ruleCreateObstacle= ruleCreateObstacle EOF )
            // InternalDomainmodel.g:793:2: iv_ruleCreateObstacle= ruleCreateObstacle EOF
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
    // InternalDomainmodel.g:799:1: ruleCreateObstacle returns [EObject current=null] : ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) ) ;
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
            // InternalDomainmodel.g:805:2: ( ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) ) )
            // InternalDomainmodel.g:806:2: ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) )
            {
            // InternalDomainmodel.g:806:2: ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) )
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==25) ) {
                int LA13_1 = input.LA(2);

                if ( (LA13_1==RULE_ID) ) {
                    int LA13_2 = input.LA(3);

                    if ( (LA13_2==11) ) {
                        alt13=1;
                    }
                    else if ( (LA13_2==26) ) {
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
                    // InternalDomainmodel.g:807:3: (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' )
                    {
                    // InternalDomainmodel.g:807:3: (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' )
                    // InternalDomainmodel.g:808:4: otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')'
                    {
                    otherlv_0=(Token)match(input,25,FOLLOW_6); 

                    				newLeafNode(otherlv_0, grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_0_0());
                    			
                    // InternalDomainmodel.g:812:4: ( (lv_name_1_0= RULE_ID ) )
                    // InternalDomainmodel.g:813:5: (lv_name_1_0= RULE_ID )
                    {
                    // InternalDomainmodel.g:813:5: (lv_name_1_0= RULE_ID )
                    // InternalDomainmodel.g:814:6: lv_name_1_0= RULE_ID
                    {
                    lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_7); 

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

                    otherlv_2=(Token)match(input,11,FOLLOW_7); 

                    				newLeafNode(otherlv_2, grammarAccess.getCreateObstacleAccess().getLeftParenthesisKeyword_0_2());
                    			
                    // InternalDomainmodel.g:834:4: ( (lv_coordinates_3_0= ruleCoordinates ) )+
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
                    	    // InternalDomainmodel.g:835:5: (lv_coordinates_3_0= ruleCoordinates )
                    	    {
                    	    // InternalDomainmodel.g:835:5: (lv_coordinates_3_0= ruleCoordinates )
                    	    // InternalDomainmodel.g:836:6: lv_coordinates_3_0= ruleCoordinates
                    	    {

                    	    						newCompositeNode(grammarAccess.getCreateObstacleAccess().getCoordinatesCoordinatesParserRuleCall_0_3_0());
                    	    					
                    	    pushFollow(FOLLOW_19);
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
                    // InternalDomainmodel.g:859:3: (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) )
                    {
                    // InternalDomainmodel.g:859:3: (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) )
                    // InternalDomainmodel.g:860:4: otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,25,FOLLOW_6); 

                    				newLeafNode(otherlv_5, grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_1_0());
                    			
                    // InternalDomainmodel.g:864:4: ( (lv_name_6_0= RULE_ID ) )
                    // InternalDomainmodel.g:865:5: (lv_name_6_0= RULE_ID )
                    {
                    // InternalDomainmodel.g:865:5: (lv_name_6_0= RULE_ID )
                    // InternalDomainmodel.g:866:6: lv_name_6_0= RULE_ID
                    {
                    lv_name_6_0=(Token)match(input,RULE_ID,FOLLOW_20); 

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

                    otherlv_7=(Token)match(input,26,FOLLOW_11); 

                    				newLeafNode(otherlv_7, grammarAccess.getCreateObstacleAccess().getFromKeyword_1_2());
                    			
                    // InternalDomainmodel.g:886:4: ( (lv_path_8_0= RULE_STRING ) )
                    // InternalDomainmodel.g:887:5: (lv_path_8_0= RULE_STRING )
                    {
                    // InternalDomainmodel.g:887:5: (lv_path_8_0= RULE_STRING )
                    // InternalDomainmodel.g:888:6: lv_path_8_0= RULE_STRING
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


    // $ANTLR start "entryRuleBuildEnvironment"
    // InternalDomainmodel.g:909:1: entryRuleBuildEnvironment returns [EObject current=null] : iv_ruleBuildEnvironment= ruleBuildEnvironment EOF ;
    public final EObject entryRuleBuildEnvironment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBuildEnvironment = null;


        try {
            // InternalDomainmodel.g:909:57: (iv_ruleBuildEnvironment= ruleBuildEnvironment EOF )
            // InternalDomainmodel.g:910:2: iv_ruleBuildEnvironment= ruleBuildEnvironment EOF
            {
             newCompositeNode(grammarAccess.getBuildEnvironmentRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBuildEnvironment=ruleBuildEnvironment();

            state._fsp--;

             current =iv_ruleBuildEnvironment; 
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
    // $ANTLR end "entryRuleBuildEnvironment"


    // $ANTLR start "ruleBuildEnvironment"
    // InternalDomainmodel.g:916:1: ruleBuildEnvironment returns [EObject current=null] : ( ( ( ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?) ) ) ;
    public final EObject ruleBuildEnvironment() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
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
        Token otherlv_14=null;
        Token otherlv_15=null;
        Token otherlv_16=null;
        Token otherlv_17=null;
        Token otherlv_18=null;
        Token otherlv_19=null;
        Token otherlv_20=null;
        Token otherlv_21=null;
        Token otherlv_23=null;
        AntlrDatatypeRuleToken lv_stats_22_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:922:2: ( ( ( ( ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?) ) ) )
            // InternalDomainmodel.g:923:2: ( ( ( ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?) ) )
            {
            // InternalDomainmodel.g:923:2: ( ( ( ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?) ) )
            // InternalDomainmodel.g:924:3: ( ( ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?) )
            {
            // InternalDomainmodel.g:924:3: ( ( ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?) )
            // InternalDomainmodel.g:925:4: ( ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?)
            {
             
            			  getUnorderedGroupHelper().enter(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup());
            			
            // InternalDomainmodel.g:928:4: ( ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?)
            // InternalDomainmodel.g:929:5: ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+ {...}?
            {
            // InternalDomainmodel.g:929:5: ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+
            int cnt19=0;
            loop19:
            do {
                int alt19=5;
                alt19 = dfa19.predict(input);
                switch (alt19) {
            	case 1 :
            	    // InternalDomainmodel.g:930:3: ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) )
            	    {
            	    // InternalDomainmodel.g:930:3: ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) )
            	    // InternalDomainmodel.g:931:4: {...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 0) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 0)");
            	    }
            	    // InternalDomainmodel.g:931:110: ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) )
            	    // InternalDomainmodel.g:932:5: ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) )
            	    {

            	    					getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 0);
            	    				
            	    // InternalDomainmodel.g:935:8: ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) )
            	    // InternalDomainmodel.g:935:9: {...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) )
            	    {
            	    if ( !((true)) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "true");
            	    }
            	    // InternalDomainmodel.g:935:18: (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) )
            	    // InternalDomainmodel.g:935:19: otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) )
            	    {
            	    otherlv_1=(Token)match(input,27,FOLLOW_7); 

            	    								newLeafNode(otherlv_1, grammarAccess.getBuildEnvironmentAccess().getRunEnvironmentKeyword_0_0());
            	    							
            	    otherlv_2=(Token)match(input,11,FOLLOW_21); 

            	    								newLeafNode(otherlv_2, grammarAccess.getBuildEnvironmentAccess().getLeftParenthesisKeyword_0_1());
            	    							
            	    otherlv_3=(Token)match(input,28,FOLLOW_22); 

            	    								newLeafNode(otherlv_3, grammarAccess.getBuildEnvironmentAccess().getMapKeyword_0_2());
            	    							
            	    otherlv_4=(Token)match(input,29,FOLLOW_6); 

            	    								newLeafNode(otherlv_4, grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_0_3());
            	    							
            	    // InternalDomainmodel.g:951:8: ( (otherlv_5= RULE_ID ) )
            	    // InternalDomainmodel.g:952:9: (otherlv_5= RULE_ID )
            	    {
            	    // InternalDomainmodel.g:952:9: (otherlv_5= RULE_ID )
            	    // InternalDomainmodel.g:953:10: otherlv_5= RULE_ID
            	    {

            	    										if (current==null) {
            	    											current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	    										}
            	    									
            	    otherlv_5=(Token)match(input,RULE_ID,FOLLOW_23); 

            	    										newLeafNode(otherlv_5, grammarAccess.getBuildEnvironmentAccess().getMapCreateMapCrossReference_0_4_0());
            	    									

            	    }


            	    }


            	    }


            	    }

            	     
            	    					getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup());
            	    				

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalDomainmodel.g:970:3: ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) )
            	    {
            	    // InternalDomainmodel.g:970:3: ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) )
            	    // InternalDomainmodel.g:971:4: {...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 1) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 1)");
            	    }
            	    // InternalDomainmodel.g:971:110: ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) )
            	    // InternalDomainmodel.g:972:5: ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) )
            	    {

            	    					getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 1);
            	    				
            	    // InternalDomainmodel.g:975:8: ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) )
            	    // InternalDomainmodel.g:975:9: {...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' )
            	    {
            	    if ( !((true)) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "true");
            	    }
            	    // InternalDomainmodel.g:975:18: (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' )
            	    // InternalDomainmodel.g:975:19: otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']'
            	    {
            	    otherlv_6=(Token)match(input,30,FOLLOW_22); 

            	    								newLeafNode(otherlv_6, grammarAccess.getBuildEnvironmentAccess().getObstaclesKeyword_1_0());
            	    							
            	    otherlv_7=(Token)match(input,29,FOLLOW_24); 

            	    								newLeafNode(otherlv_7, grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_1_1());
            	    							
            	    otherlv_8=(Token)match(input,31,FOLLOW_25); 

            	    								newLeafNode(otherlv_8, grammarAccess.getBuildEnvironmentAccess().getLeftSquareBracketKeyword_1_2());
            	    							
            	    // InternalDomainmodel.g:987:8: ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )?
            	    int alt15=2;
            	    int LA15_0 = input.LA(1);

            	    if ( (LA15_0==RULE_ID) ) {
            	        alt15=1;
            	    }
            	    switch (alt15) {
            	        case 1 :
            	            // InternalDomainmodel.g:988:9: ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )*
            	            {
            	            // InternalDomainmodel.g:988:9: ( (otherlv_9= RULE_ID ) )
            	            // InternalDomainmodel.g:989:10: (otherlv_9= RULE_ID )
            	            {
            	            // InternalDomainmodel.g:989:10: (otherlv_9= RULE_ID )
            	            // InternalDomainmodel.g:990:11: otherlv_9= RULE_ID
            	            {

            	            											if (current==null) {
            	            												current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	            											}
            	            										
            	            otherlv_9=(Token)match(input,RULE_ID,FOLLOW_26); 

            	            											newLeafNode(otherlv_9, grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleCrossReference_1_3_0_0());
            	            										

            	            }


            	            }

            	            // InternalDomainmodel.g:1001:9: (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )*
            	            loop14:
            	            do {
            	                int alt14=2;
            	                int LA14_0 = input.LA(1);

            	                if ( (LA14_0==32) ) {
            	                    alt14=1;
            	                }


            	                switch (alt14) {
            	            	case 1 :
            	            	    // InternalDomainmodel.g:1002:10: otherlv_10= ',' ( (otherlv_11= RULE_ID ) )
            	            	    {
            	            	    otherlv_10=(Token)match(input,32,FOLLOW_6); 

            	            	    										newLeafNode(otherlv_10, grammarAccess.getBuildEnvironmentAccess().getCommaKeyword_1_3_1_0());
            	            	    									
            	            	    // InternalDomainmodel.g:1006:10: ( (otherlv_11= RULE_ID ) )
            	            	    // InternalDomainmodel.g:1007:11: (otherlv_11= RULE_ID )
            	            	    {
            	            	    // InternalDomainmodel.g:1007:11: (otherlv_11= RULE_ID )
            	            	    // InternalDomainmodel.g:1008:12: otherlv_11= RULE_ID
            	            	    {

            	            	    												if (current==null) {
            	            	    													current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	            	    												}
            	            	    											
            	            	    otherlv_11=(Token)match(input,RULE_ID,FOLLOW_26); 

            	            	    												newLeafNode(otherlv_11, grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleCrossReference_1_3_1_1_0());
            	            	    											

            	            	    }


            	            	    }


            	            	    }
            	            	    break;

            	            	default :
            	            	    break loop14;
            	                }
            	            } while (true);


            	            }
            	            break;

            	    }

            	    otherlv_12=(Token)match(input,33,FOLLOW_23); 

            	    								newLeafNode(otherlv_12, grammarAccess.getBuildEnvironmentAccess().getRightSquareBracketKeyword_1_4());
            	    							

            	    }


            	    }

            	     
            	    					getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup());
            	    				

            	    }


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalDomainmodel.g:1031:3: ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) )
            	    {
            	    // InternalDomainmodel.g:1031:3: ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) )
            	    // InternalDomainmodel.g:1032:4: {...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 2) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 2)");
            	    }
            	    // InternalDomainmodel.g:1032:110: ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) )
            	    // InternalDomainmodel.g:1033:5: ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) )
            	    {

            	    					getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 2);
            	    				
            	    // InternalDomainmodel.g:1036:8: ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) )
            	    // InternalDomainmodel.g:1036:9: {...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' )
            	    {
            	    if ( !((true)) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "true");
            	    }
            	    // InternalDomainmodel.g:1036:18: (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' )
            	    // InternalDomainmodel.g:1036:19: otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']'
            	    {
            	    otherlv_13=(Token)match(input,34,FOLLOW_22); 

            	    								newLeafNode(otherlv_13, grammarAccess.getBuildEnvironmentAccess().getDronesKeyword_2_0());
            	    							
            	    otherlv_14=(Token)match(input,29,FOLLOW_24); 

            	    								newLeafNode(otherlv_14, grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_1());
            	    							
            	    otherlv_15=(Token)match(input,31,FOLLOW_25); 

            	    								newLeafNode(otherlv_15, grammarAccess.getBuildEnvironmentAccess().getLeftSquareBracketKeyword_2_2());
            	    							
            	    // InternalDomainmodel.g:1048:8: ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )?
            	    int alt17=2;
            	    int LA17_0 = input.LA(1);

            	    if ( (LA17_0==RULE_ID) ) {
            	        alt17=1;
            	    }
            	    switch (alt17) {
            	        case 1 :
            	            // InternalDomainmodel.g:1049:9: ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )*
            	            {
            	            // InternalDomainmodel.g:1049:9: ( (otherlv_16= RULE_ID ) )
            	            // InternalDomainmodel.g:1050:10: (otherlv_16= RULE_ID )
            	            {
            	            // InternalDomainmodel.g:1050:10: (otherlv_16= RULE_ID )
            	            // InternalDomainmodel.g:1051:11: otherlv_16= RULE_ID
            	            {

            	            											if (current==null) {
            	            												current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	            											}
            	            										
            	            otherlv_16=(Token)match(input,RULE_ID,FOLLOW_26); 

            	            											newLeafNode(otherlv_16, grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneCrossReference_2_3_0_0());
            	            										

            	            }


            	            }

            	            // InternalDomainmodel.g:1062:9: (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )*
            	            loop16:
            	            do {
            	                int alt16=2;
            	                int LA16_0 = input.LA(1);

            	                if ( (LA16_0==32) ) {
            	                    alt16=1;
            	                }


            	                switch (alt16) {
            	            	case 1 :
            	            	    // InternalDomainmodel.g:1063:10: otherlv_17= ',' ( (otherlv_18= RULE_ID ) )
            	            	    {
            	            	    otherlv_17=(Token)match(input,32,FOLLOW_6); 

            	            	    										newLeafNode(otherlv_17, grammarAccess.getBuildEnvironmentAccess().getCommaKeyword_2_3_1_0());
            	            	    									
            	            	    // InternalDomainmodel.g:1067:10: ( (otherlv_18= RULE_ID ) )
            	            	    // InternalDomainmodel.g:1068:11: (otherlv_18= RULE_ID )
            	            	    {
            	            	    // InternalDomainmodel.g:1068:11: (otherlv_18= RULE_ID )
            	            	    // InternalDomainmodel.g:1069:12: otherlv_18= RULE_ID
            	            	    {

            	            	    												if (current==null) {
            	            	    													current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	            	    												}
            	            	    											
            	            	    otherlv_18=(Token)match(input,RULE_ID,FOLLOW_26); 

            	            	    												newLeafNode(otherlv_18, grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneCrossReference_2_3_1_1_0());
            	            	    											

            	            	    }


            	            	    }


            	            	    }
            	            	    break;

            	            	default :
            	            	    break loop16;
            	                }
            	            } while (true);


            	            }
            	            break;

            	    }

            	    otherlv_19=(Token)match(input,33,FOLLOW_23); 

            	    								newLeafNode(otherlv_19, grammarAccess.getBuildEnvironmentAccess().getRightSquareBracketKeyword_2_4());
            	    							

            	    }


            	    }

            	     
            	    					getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup());
            	    				

            	    }


            	    }


            	    }
            	    break;
            	case 4 :
            	    // InternalDomainmodel.g:1092:3: ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) )
            	    {
            	    // InternalDomainmodel.g:1092:3: ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) )
            	    // InternalDomainmodel.g:1093:4: {...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 3) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 3)");
            	    }
            	    // InternalDomainmodel.g:1093:110: ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) )
            	    // InternalDomainmodel.g:1094:5: ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) )
            	    {

            	    					getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 3);
            	    				
            	    // InternalDomainmodel.g:1097:8: ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) )
            	    // InternalDomainmodel.g:1097:9: {...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' )
            	    {
            	    if ( !((true)) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "true");
            	    }
            	    // InternalDomainmodel.g:1097:18: ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' )
            	    // InternalDomainmodel.g:1097:19: (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')'
            	    {
            	    // InternalDomainmodel.g:1097:19: (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )?
            	    int alt18=2;
            	    int LA18_0 = input.LA(1);

            	    if ( (LA18_0==35) ) {
            	        alt18=1;
            	    }
            	    switch (alt18) {
            	        case 1 :
            	            // InternalDomainmodel.g:1098:9: otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) )
            	            {
            	            otherlv_20=(Token)match(input,35,FOLLOW_22); 

            	            									newLeafNode(otherlv_20, grammarAccess.getBuildEnvironmentAccess().getStatsKeyword_3_0_0());
            	            								
            	            otherlv_21=(Token)match(input,29,FOLLOW_27); 

            	            									newLeafNode(otherlv_21, grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_3_0_1());
            	            								
            	            // InternalDomainmodel.g:1106:9: ( (lv_stats_22_0= ruleBOOL ) )
            	            // InternalDomainmodel.g:1107:10: (lv_stats_22_0= ruleBOOL )
            	            {
            	            // InternalDomainmodel.g:1107:10: (lv_stats_22_0= ruleBOOL )
            	            // InternalDomainmodel.g:1108:11: lv_stats_22_0= ruleBOOL
            	            {

            	            											newCompositeNode(grammarAccess.getBuildEnvironmentAccess().getStatsBOOLParserRuleCall_3_0_2_0());
            	            										
            	            pushFollow(FOLLOW_5);
            	            lv_stats_22_0=ruleBOOL();

            	            state._fsp--;


            	            											if (current==null) {
            	            												current = createModelElementForParent(grammarAccess.getBuildEnvironmentRule());
            	            											}
            	            											set(
            	            												current,
            	            												"stats",
            	            												lv_stats_22_0,
            	            												"mde.coursework.group_ad.Domainmodel.BOOL");
            	            											afterParserOrEnumRuleCall();
            	            										

            	            }


            	            }


            	            }
            	            break;

            	    }

            	    otherlv_23=(Token)match(input,12,FOLLOW_23); 

            	    								newLeafNode(otherlv_23, grammarAccess.getBuildEnvironmentAccess().getRightParenthesisKeyword_3_1());
            	    							

            	    }


            	    }

            	     
            	    					getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup());
            	    				

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt19 >= 1 ) break loop19;
                        EarlyExitException eee =
                            new EarlyExitException(19, input);
                        throw eee;
                }
                cnt19++;
            } while (true);

            if ( ! getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup()) ) {
                throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup())");
            }

            }


            }

             
            			  getUnorderedGroupHelper().leave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup());
            			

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
    // $ANTLR end "ruleBuildEnvironment"


    // $ANTLR start "entryRulePrintStatsCommand"
    // InternalDomainmodel.g:1147:1: entryRulePrintStatsCommand returns [EObject current=null] : iv_rulePrintStatsCommand= rulePrintStatsCommand EOF ;
    public final EObject entryRulePrintStatsCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePrintStatsCommand = null;


        try {
            // InternalDomainmodel.g:1147:58: (iv_rulePrintStatsCommand= rulePrintStatsCommand EOF )
            // InternalDomainmodel.g:1148:2: iv_rulePrintStatsCommand= rulePrintStatsCommand EOF
            {
             newCompositeNode(grammarAccess.getPrintStatsCommandRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePrintStatsCommand=rulePrintStatsCommand();

            state._fsp--;

             current =iv_rulePrintStatsCommand; 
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
    // $ANTLR end "entryRulePrintStatsCommand"


    // $ANTLR start "rulePrintStatsCommand"
    // InternalDomainmodel.g:1154:1: rulePrintStatsCommand returns [EObject current=null] : (otherlv_0= 'print stats for drones' otherlv_1= '[' ( (otherlv_2= RULE_ID ) ) (otherlv_3= ',' ( (otherlv_4= RULE_ID ) ) )* otherlv_5= ']' ) ;
    public final EObject rulePrintStatsCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1160:2: ( (otherlv_0= 'print stats for drones' otherlv_1= '[' ( (otherlv_2= RULE_ID ) ) (otherlv_3= ',' ( (otherlv_4= RULE_ID ) ) )* otherlv_5= ']' ) )
            // InternalDomainmodel.g:1161:2: (otherlv_0= 'print stats for drones' otherlv_1= '[' ( (otherlv_2= RULE_ID ) ) (otherlv_3= ',' ( (otherlv_4= RULE_ID ) ) )* otherlv_5= ']' )
            {
            // InternalDomainmodel.g:1161:2: (otherlv_0= 'print stats for drones' otherlv_1= '[' ( (otherlv_2= RULE_ID ) ) (otherlv_3= ',' ( (otherlv_4= RULE_ID ) ) )* otherlv_5= ']' )
            // InternalDomainmodel.g:1162:3: otherlv_0= 'print stats for drones' otherlv_1= '[' ( (otherlv_2= RULE_ID ) ) (otherlv_3= ',' ( (otherlv_4= RULE_ID ) ) )* otherlv_5= ']'
            {
            otherlv_0=(Token)match(input,36,FOLLOW_24); 

            			newLeafNode(otherlv_0, grammarAccess.getPrintStatsCommandAccess().getPrintStatsForDronesKeyword_0());
            		
            otherlv_1=(Token)match(input,31,FOLLOW_6); 

            			newLeafNode(otherlv_1, grammarAccess.getPrintStatsCommandAccess().getLeftSquareBracketKeyword_1());
            		
            // InternalDomainmodel.g:1170:3: ( (otherlv_2= RULE_ID ) )
            // InternalDomainmodel.g:1171:4: (otherlv_2= RULE_ID )
            {
            // InternalDomainmodel.g:1171:4: (otherlv_2= RULE_ID )
            // InternalDomainmodel.g:1172:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPrintStatsCommandRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_26); 

            					newLeafNode(otherlv_2, grammarAccess.getPrintStatsCommandAccess().getDronesCreateDroneCrossReference_2_0());
            				

            }


            }

            // InternalDomainmodel.g:1183:3: (otherlv_3= ',' ( (otherlv_4= RULE_ID ) ) )*
            loop20:
            do {
                int alt20=2;
                int LA20_0 = input.LA(1);

                if ( (LA20_0==32) ) {
                    alt20=1;
                }


                switch (alt20) {
            	case 1 :
            	    // InternalDomainmodel.g:1184:4: otherlv_3= ',' ( (otherlv_4= RULE_ID ) )
            	    {
            	    otherlv_3=(Token)match(input,32,FOLLOW_6); 

            	    				newLeafNode(otherlv_3, grammarAccess.getPrintStatsCommandAccess().getCommaKeyword_3_0());
            	    			
            	    // InternalDomainmodel.g:1188:4: ( (otherlv_4= RULE_ID ) )
            	    // InternalDomainmodel.g:1189:5: (otherlv_4= RULE_ID )
            	    {
            	    // InternalDomainmodel.g:1189:5: (otherlv_4= RULE_ID )
            	    // InternalDomainmodel.g:1190:6: otherlv_4= RULE_ID
            	    {

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getPrintStatsCommandRule());
            	    						}
            	    					
            	    otherlv_4=(Token)match(input,RULE_ID,FOLLOW_26); 

            	    						newLeafNode(otherlv_4, grammarAccess.getPrintStatsCommandAccess().getDronesCreateDroneCrossReference_3_1_0());
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop20;
                }
            } while (true);

            otherlv_5=(Token)match(input,33,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getPrintStatsCommandAccess().getRightSquareBracketKeyword_4());
            		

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
    // $ANTLR end "rulePrintStatsCommand"


    // $ANTLR start "entryRuleBOOL"
    // InternalDomainmodel.g:1210:1: entryRuleBOOL returns [String current=null] : iv_ruleBOOL= ruleBOOL EOF ;
    public final String entryRuleBOOL() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleBOOL = null;


        try {
            // InternalDomainmodel.g:1210:44: (iv_ruleBOOL= ruleBOOL EOF )
            // InternalDomainmodel.g:1211:2: iv_ruleBOOL= ruleBOOL EOF
            {
             newCompositeNode(grammarAccess.getBOOLRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBOOL=ruleBOOL();

            state._fsp--;

             current =iv_ruleBOOL.getText(); 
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
    // $ANTLR end "entryRuleBOOL"


    // $ANTLR start "ruleBOOL"
    // InternalDomainmodel.g:1217:1: ruleBOOL returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'true' | kw= 'false' ) ;
    public final AntlrDatatypeRuleToken ruleBOOL() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1223:2: ( (kw= 'true' | kw= 'false' ) )
            // InternalDomainmodel.g:1224:2: (kw= 'true' | kw= 'false' )
            {
            // InternalDomainmodel.g:1224:2: (kw= 'true' | kw= 'false' )
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==37) ) {
                alt21=1;
            }
            else if ( (LA21_0==38) ) {
                alt21=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 21, 0, input);

                throw nvae;
            }
            switch (alt21) {
                case 1 :
                    // InternalDomainmodel.g:1225:3: kw= 'true'
                    {
                    kw=(Token)match(input,37,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBOOLAccess().getTrueKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:1231:3: kw= 'false'
                    {
                    kw=(Token)match(input,38,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBOOLAccess().getFalseKeyword_1());
                    		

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
    // $ANTLR end "ruleBOOL"


    // $ANTLR start "entryRuleFLOAT"
    // InternalDomainmodel.g:1240:1: entryRuleFLOAT returns [String current=null] : iv_ruleFLOAT= ruleFLOAT EOF ;
    public final String entryRuleFLOAT() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleFLOAT = null;


        try {
            // InternalDomainmodel.g:1240:45: (iv_ruleFLOAT= ruleFLOAT EOF )
            // InternalDomainmodel.g:1241:2: iv_ruleFLOAT= ruleFLOAT EOF
            {
             newCompositeNode(grammarAccess.getFLOATRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleFLOAT=ruleFLOAT();

            state._fsp--;

             current =iv_ruleFLOAT.getText(); 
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
    // $ANTLR end "entryRuleFLOAT"


    // $ANTLR start "ruleFLOAT"
    // InternalDomainmodel.g:1247:1: ruleFLOAT returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )? ) ;
    public final AntlrDatatypeRuleToken ruleFLOAT() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_INT_0=null;
        Token kw=null;
        Token this_INT_2=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1253:2: ( (this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )? ) )
            // InternalDomainmodel.g:1254:2: (this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )? )
            {
            // InternalDomainmodel.g:1254:2: (this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )? )
            // InternalDomainmodel.g:1255:3: this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )?
            {
            this_INT_0=(Token)match(input,RULE_INT,FOLLOW_28); 

            			current.merge(this_INT_0);
            		

            			newLeafNode(this_INT_0, grammarAccess.getFLOATAccess().getINTTerminalRuleCall_0());
            		
            // InternalDomainmodel.g:1262:3: (kw= '.' (this_INT_2= RULE_INT )? )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==39) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalDomainmodel.g:1263:4: kw= '.' (this_INT_2= RULE_INT )?
                    {
                    kw=(Token)match(input,39,FOLLOW_29); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getFLOATAccess().getFullStopKeyword_1_0());
                    			
                    // InternalDomainmodel.g:1268:4: (this_INT_2= RULE_INT )?
                    int alt22=2;
                    int LA22_0 = input.LA(1);

                    if ( (LA22_0==RULE_INT) ) {
                        alt22=1;
                    }
                    switch (alt22) {
                        case 1 :
                            // InternalDomainmodel.g:1269:5: this_INT_2= RULE_INT
                            {
                            this_INT_2=(Token)match(input,RULE_INT,FOLLOW_2); 

                            					current.merge(this_INT_2);
                            				

                            					newLeafNode(this_INT_2, grammarAccess.getFLOATAccess().getINTTerminalRuleCall_1_1());
                            				

                            }
                            break;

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
    // $ANTLR end "ruleFLOAT"


    // $ANTLR start "ruleSetupType"
    // InternalDomainmodel.g:1282:1: ruleSetupType returns [Enumerator current=null] : ( (enumLiteral_0= 'automatic' ) | (enumLiteral_1= 'manual' ) ) ;
    public final Enumerator ruleSetupType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1288:2: ( ( (enumLiteral_0= 'automatic' ) | (enumLiteral_1= 'manual' ) ) )
            // InternalDomainmodel.g:1289:2: ( (enumLiteral_0= 'automatic' ) | (enumLiteral_1= 'manual' ) )
            {
            // InternalDomainmodel.g:1289:2: ( (enumLiteral_0= 'automatic' ) | (enumLiteral_1= 'manual' ) )
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==40) ) {
                alt24=1;
            }
            else if ( (LA24_0==41) ) {
                alt24=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 24, 0, input);

                throw nvae;
            }
            switch (alt24) {
                case 1 :
                    // InternalDomainmodel.g:1290:3: (enumLiteral_0= 'automatic' )
                    {
                    // InternalDomainmodel.g:1290:3: (enumLiteral_0= 'automatic' )
                    // InternalDomainmodel.g:1291:4: enumLiteral_0= 'automatic'
                    {
                    enumLiteral_0=(Token)match(input,40,FOLLOW_2); 

                    				current = grammarAccess.getSetupTypeAccess().getAutomaticEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getSetupTypeAccess().getAutomaticEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:1298:3: (enumLiteral_1= 'manual' )
                    {
                    // InternalDomainmodel.g:1298:3: (enumLiteral_1= 'manual' )
                    // InternalDomainmodel.g:1299:4: enumLiteral_1= 'manual'
                    {
                    enumLiteral_1=(Token)match(input,41,FOLLOW_2); 

                    				current = grammarAccess.getSetupTypeAccess().getManualEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getSetupTypeAccess().getManualEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "ruleSetupType"

    // Delegated rules


    protected DFA19 dfa19 = new DFA19(this);
    static final String dfa_1s = "\13\uffff";
    static final String dfa_2s = "\1\1\12\uffff";
    static final String dfa_3s = "\1\14\1\uffff\5\0\4\uffff";
    static final String dfa_4s = "\1\44\1\uffff\5\0\4\uffff";
    static final String dfa_5s = "\1\uffff\1\5\5\uffff\1\1\1\2\1\3\1\4";
    static final String dfa_6s = "\2\uffff\1\2\1\4\1\3\1\0\1\1\4\uffff}>";
    static final String[] dfa_7s = {
            "\1\6\1\1\1\uffff\1\1\1\uffff\1\1\6\uffff\2\1\1\uffff\1\2\2\uffff\1\3\3\uffff\1\4\1\5\1\1",
            "",
            "\1\uffff",
            "\1\uffff",
            "\1\uffff",
            "\1\uffff",
            "\1\uffff",
            "",
            "",
            "",
            ""
    };

    static final short[] dfa_1 = DFA.unpackEncodedString(dfa_1s);
    static final short[] dfa_2 = DFA.unpackEncodedString(dfa_2s);
    static final char[] dfa_3 = DFA.unpackEncodedStringToUnsignedChars(dfa_3s);
    static final char[] dfa_4 = DFA.unpackEncodedStringToUnsignedChars(dfa_4s);
    static final short[] dfa_5 = DFA.unpackEncodedString(dfa_5s);
    static final short[] dfa_6 = DFA.unpackEncodedString(dfa_6s);
    static final short[][] dfa_7 = unpackEncodedStringArray(dfa_7s);

    class DFA19 extends DFA {

        public DFA19(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 19;
            this.eot = dfa_1;
            this.eof = dfa_2;
            this.min = dfa_3;
            this.max = dfa_4;
            this.accept = dfa_5;
            this.special = dfa_6;
            this.transition = dfa_7;
        }
        public String getDescription() {
            return "()+ loopback of 929:5: ( ({...}? => ( ({...}? => (otherlv_1= 'run environment' otherlv_2= '(' otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* )? otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* )? otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => ( (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )? otherlv_23= ')' ) ) ) ) )+";
        }
        public int specialStateTransition(int s, IntStream _input) throws NoViableAltException {
            TokenStream input = (TokenStream)_input;
        	int _s = s;
            switch ( s ) {
                    case 0 : 
                        int LA19_5 = input.LA(1);

                         
                        int index19_5 = input.index();
                        input.rewind();
                        s = -1;
                        if ( getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 3) ) {s = 10;}

                        else if ( getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup()) ) {s = 1;}

                         
                        input.seek(index19_5);
                        if ( s>=0 ) return s;
                        break;
                    case 1 : 
                        int LA19_6 = input.LA(1);

                         
                        int index19_6 = input.index();
                        input.rewind();
                        s = -1;
                        if ( getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 3) ) {s = 10;}

                        else if ( getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup()) ) {s = 1;}

                         
                        input.seek(index19_6);
                        if ( s>=0 ) return s;
                        break;
                    case 2 : 
                        int LA19_2 = input.LA(1);

                         
                        int index19_2 = input.index();
                        input.rewind();
                        s = -1;
                        if ( getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 0) ) {s = 7;}

                        else if ( getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup()) ) {s = 1;}

                         
                        input.seek(index19_2);
                        if ( s>=0 ) return s;
                        break;
                    case 3 : 
                        int LA19_4 = input.LA(1);

                         
                        int index19_4 = input.index();
                        input.rewind();
                        s = -1;
                        if ( getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 2) ) {s = 9;}

                        else if ( getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup()) ) {s = 1;}

                         
                        input.seek(index19_4);
                        if ( s>=0 ) return s;
                        break;
                    case 4 : 
                        int LA19_3 = input.LA(1);

                         
                        int index19_3 = input.index();
                        input.rewind();
                        s = -1;
                        if ( getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup(), 1) ) {s = 8;}

                        else if ( getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup()) ) {s = 1;}

                         
                        input.seek(index19_3);
                        if ( s>=0 ) return s;
                        break;
            }
            NoViableAltException nvae =
                new NoViableAltException(getDescription(), 19, _s, input);
            error(nvae);
            throw nvae;
        }
    }
 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000001C4B02B002L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000800L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000011000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000FD1000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000F91000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000F81000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000F01000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000E01000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000C01000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000801000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000030000000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000001800L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000C48001002L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000200000020L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000300000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000006000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000008000000002L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000000012L});

}
