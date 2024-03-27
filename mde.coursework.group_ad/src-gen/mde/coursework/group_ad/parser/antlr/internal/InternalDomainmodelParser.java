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
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'('", "')'", "'create map'", "'area ='", "'create payload'", "'mass ='", "'create drone'", "'name ='", "'speed ='", "'energy ='", "'start ='", "'end ='", "'payload ='", "'2D'", "'3D'", "'config'", "'dimension'", "'create obstacle'", "'from'", "'run environment'", "'map'", "'='", "'obstacles'", "'['", "','", "']'", "'drones'", "'stats'", "'true'", "'false'", "'.'"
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
    // InternalDomainmodel.g:64:1: entryRuleDroneProgram returns [EObject current=null] : iv_ruleDroneProgram= ruleDroneProgram EOF ;
    public final EObject entryRuleDroneProgram() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDroneProgram = null;


        try {
            // InternalDomainmodel.g:64:53: (iv_ruleDroneProgram= ruleDroneProgram EOF )
            // InternalDomainmodel.g:65:2: iv_ruleDroneProgram= ruleDroneProgram EOF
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
    // InternalDomainmodel.g:71:1: ruleDroneProgram returns [EObject current=null] : ( (lv_elements_0_0= ruleElement ) )* ;
    public final EObject ruleDroneProgram() throws RecognitionException {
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

                if ( (LA1_0==13||LA1_0==15||LA1_0==17||LA1_0==26||LA1_0==28||LA1_0==30) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalDomainmodel.g:79:3: (lv_elements_0_0= ruleElement )
            	    {
            	    // InternalDomainmodel.g:79:3: (lv_elements_0_0= ruleElement )
            	    // InternalDomainmodel.g:80:4: lv_elements_0_0= ruleElement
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
    // InternalDomainmodel.g:107:1: ruleElement returns [EObject current=null] : (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_BuildEnvironment_3= ruleBuildEnvironment | this_CreatePayload_4= ruleCreatePayload | this_ConfigCommand_5= ruleConfigCommand ) ;
    public final EObject ruleElement() throws RecognitionException {
        EObject current = null;

        EObject this_CreateMap_0 = null;

        EObject this_CreateDrone_1 = null;

        EObject this_CreateObstacle_2 = null;

        EObject this_BuildEnvironment_3 = null;

        EObject this_CreatePayload_4 = null;

        EObject this_ConfigCommand_5 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:113:2: ( (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_BuildEnvironment_3= ruleBuildEnvironment | this_CreatePayload_4= ruleCreatePayload | this_ConfigCommand_5= ruleConfigCommand ) )
            // InternalDomainmodel.g:114:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_BuildEnvironment_3= ruleBuildEnvironment | this_CreatePayload_4= ruleCreatePayload | this_ConfigCommand_5= ruleConfigCommand )
            {
            // InternalDomainmodel.g:114:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacle_2= ruleCreateObstacle | this_BuildEnvironment_3= ruleBuildEnvironment | this_CreatePayload_4= ruleCreatePayload | this_ConfigCommand_5= ruleConfigCommand )
            int alt2=6;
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
            case 28:
                {
                alt2=3;
                }
                break;
            case 30:
                {
                alt2=4;
                }
                break;
            case 15:
                {
                alt2=5;
                }
                break;
            case 26:
                {
                alt2=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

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
                    // InternalDomainmodel.g:142:3: this_BuildEnvironment_3= ruleBuildEnvironment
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
                    // InternalDomainmodel.g:151:3: this_CreatePayload_4= ruleCreatePayload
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
                    // InternalDomainmodel.g:160:3: this_ConfigCommand_5= ruleConfigCommand
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getConfigCommandParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_ConfigCommand_5=ruleConfigCommand();

                    state._fsp--;


                    			current = this_ConfigCommand_5;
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
    // InternalDomainmodel.g:172:1: entryRuleCoordinates returns [EObject current=null] : iv_ruleCoordinates= ruleCoordinates EOF ;
    public final EObject entryRuleCoordinates() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCoordinates = null;


        try {
            // InternalDomainmodel.g:172:52: (iv_ruleCoordinates= ruleCoordinates EOF )
            // InternalDomainmodel.g:173:2: iv_ruleCoordinates= ruleCoordinates EOF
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
    // InternalDomainmodel.g:179:1: ruleCoordinates returns [EObject current=null] : (this_Coordinates2D_0= ruleCoordinates2D | this_Coordinates3D_1= ruleCoordinates3D ) ;
    public final EObject ruleCoordinates() throws RecognitionException {
        EObject current = null;

        EObject this_Coordinates2D_0 = null;

        EObject this_Coordinates3D_1 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:185:2: ( (this_Coordinates2D_0= ruleCoordinates2D | this_Coordinates3D_1= ruleCoordinates3D ) )
            // InternalDomainmodel.g:186:2: (this_Coordinates2D_0= ruleCoordinates2D | this_Coordinates3D_1= ruleCoordinates3D )
            {
            // InternalDomainmodel.g:186:2: (this_Coordinates2D_0= ruleCoordinates2D | this_Coordinates3D_1= ruleCoordinates3D )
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
                    // InternalDomainmodel.g:187:3: this_Coordinates2D_0= ruleCoordinates2D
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
                    // InternalDomainmodel.g:196:3: this_Coordinates3D_1= ruleCoordinates3D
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
    // InternalDomainmodel.g:208:1: entryRuleCoordinates2D returns [EObject current=null] : iv_ruleCoordinates2D= ruleCoordinates2D EOF ;
    public final EObject entryRuleCoordinates2D() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCoordinates2D = null;


        try {
            // InternalDomainmodel.g:208:54: (iv_ruleCoordinates2D= ruleCoordinates2D EOF )
            // InternalDomainmodel.g:209:2: iv_ruleCoordinates2D= ruleCoordinates2D EOF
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
    // InternalDomainmodel.g:215:1: ruleCoordinates2D returns [EObject current=null] : (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')' ) ;
    public final EObject ruleCoordinates2D() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_x_1_0=null;
        Token lv_y_2_0=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:221:2: ( (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')' ) )
            // InternalDomainmodel.g:222:2: (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')' )
            {
            // InternalDomainmodel.g:222:2: (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')' )
            // InternalDomainmodel.g:223:3: otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCoordinates2DAccess().getLeftParenthesisKeyword_0());
            		
            // InternalDomainmodel.g:227:3: ( (lv_x_1_0= RULE_INT ) )
            // InternalDomainmodel.g:228:4: (lv_x_1_0= RULE_INT )
            {
            // InternalDomainmodel.g:228:4: (lv_x_1_0= RULE_INT )
            // InternalDomainmodel.g:229:5: lv_x_1_0= RULE_INT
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

            // InternalDomainmodel.g:245:3: ( (lv_y_2_0= RULE_INT ) )
            // InternalDomainmodel.g:246:4: (lv_y_2_0= RULE_INT )
            {
            // InternalDomainmodel.g:246:4: (lv_y_2_0= RULE_INT )
            // InternalDomainmodel.g:247:5: lv_y_2_0= RULE_INT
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
    // InternalDomainmodel.g:271:1: entryRuleCoordinates3D returns [EObject current=null] : iv_ruleCoordinates3D= ruleCoordinates3D EOF ;
    public final EObject entryRuleCoordinates3D() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCoordinates3D = null;


        try {
            // InternalDomainmodel.g:271:54: (iv_ruleCoordinates3D= ruleCoordinates3D EOF )
            // InternalDomainmodel.g:272:2: iv_ruleCoordinates3D= ruleCoordinates3D EOF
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
    // InternalDomainmodel.g:278:1: ruleCoordinates3D returns [EObject current=null] : (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')' ) ;
    public final EObject ruleCoordinates3D() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_x_1_0=null;
        Token lv_y_2_0=null;
        Token lv_z_3_0=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:284:2: ( (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')' ) )
            // InternalDomainmodel.g:285:2: (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')' )
            {
            // InternalDomainmodel.g:285:2: (otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')' )
            // InternalDomainmodel.g:286:3: otherlv_0= '(' ( (lv_x_1_0= RULE_INT ) ) ( (lv_y_2_0= RULE_INT ) ) ( (lv_z_3_0= RULE_INT ) ) otherlv_4= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCoordinates3DAccess().getLeftParenthesisKeyword_0());
            		
            // InternalDomainmodel.g:290:3: ( (lv_x_1_0= RULE_INT ) )
            // InternalDomainmodel.g:291:4: (lv_x_1_0= RULE_INT )
            {
            // InternalDomainmodel.g:291:4: (lv_x_1_0= RULE_INT )
            // InternalDomainmodel.g:292:5: lv_x_1_0= RULE_INT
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

            // InternalDomainmodel.g:308:3: ( (lv_y_2_0= RULE_INT ) )
            // InternalDomainmodel.g:309:4: (lv_y_2_0= RULE_INT )
            {
            // InternalDomainmodel.g:309:4: (lv_y_2_0= RULE_INT )
            // InternalDomainmodel.g:310:5: lv_y_2_0= RULE_INT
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

            // InternalDomainmodel.g:326:3: ( (lv_z_3_0= RULE_INT ) )
            // InternalDomainmodel.g:327:4: (lv_z_3_0= RULE_INT )
            {
            // InternalDomainmodel.g:327:4: (lv_z_3_0= RULE_INT )
            // InternalDomainmodel.g:328:5: lv_z_3_0= RULE_INT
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
    // InternalDomainmodel.g:352:1: entryRuleCreateMap returns [EObject current=null] : iv_ruleCreateMap= ruleCreateMap EOF ;
    public final EObject entryRuleCreateMap() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateMap = null;


        try {
            // InternalDomainmodel.g:352:50: (iv_ruleCreateMap= ruleCreateMap EOF )
            // InternalDomainmodel.g:353:2: iv_ruleCreateMap= ruleCreateMap EOF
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
    // InternalDomainmodel.g:359:1: ruleCreateMap returns [EObject current=null] : (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')' ) ;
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
            // InternalDomainmodel.g:365:2: ( (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')' ) )
            // InternalDomainmodel.g:366:2: (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')' )
            {
            // InternalDomainmodel.g:366:2: (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')' )
            // InternalDomainmodel.g:367:3: otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'area =' ( (lv_area_4_0= ruleCoordinates ) ) otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,13,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateMapAccess().getCreateMapKeyword_0());
            		
            // InternalDomainmodel.g:371:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:372:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:372:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:373:5: lv_name_1_0= RULE_ID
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
            		
            // InternalDomainmodel.g:397:3: ( (lv_area_4_0= ruleCoordinates ) )
            // InternalDomainmodel.g:398:4: (lv_area_4_0= ruleCoordinates )
            {
            // InternalDomainmodel.g:398:4: (lv_area_4_0= ruleCoordinates )
            // InternalDomainmodel.g:399:5: lv_area_4_0= ruleCoordinates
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
    // InternalDomainmodel.g:424:1: entryRuleCreatePayload returns [EObject current=null] : iv_ruleCreatePayload= ruleCreatePayload EOF ;
    public final EObject entryRuleCreatePayload() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreatePayload = null;


        try {
            // InternalDomainmodel.g:424:54: (iv_ruleCreatePayload= ruleCreatePayload EOF )
            // InternalDomainmodel.g:425:2: iv_ruleCreatePayload= ruleCreatePayload EOF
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
    // InternalDomainmodel.g:431:1: ruleCreatePayload returns [EObject current=null] : (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')' ) ;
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
            // InternalDomainmodel.g:437:2: ( (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')' ) )
            // InternalDomainmodel.g:438:2: (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')' )
            {
            // InternalDomainmodel.g:438:2: (otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')' )
            // InternalDomainmodel.g:439:3: otherlv_0= 'create payload' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )? otherlv_5= ')'
            {
            otherlv_0=(Token)match(input,15,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getCreatePayloadAccess().getCreatePayloadKeyword_0());
            		
            // InternalDomainmodel.g:443:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:444:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:444:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:445:5: lv_name_1_0= RULE_ID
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
            		
            // InternalDomainmodel.g:465:3: (otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==16) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalDomainmodel.g:466:4: otherlv_3= 'mass =' ( (lv_mass_4_0= ruleFLOAT ) )
                    {
                    otherlv_3=(Token)match(input,16,FOLLOW_4); 

                    				newLeafNode(otherlv_3, grammarAccess.getCreatePayloadAccess().getMassKeyword_3_0());
                    			
                    // InternalDomainmodel.g:470:4: ( (lv_mass_4_0= ruleFLOAT ) )
                    // InternalDomainmodel.g:471:5: (lv_mass_4_0= ruleFLOAT )
                    {
                    // InternalDomainmodel.g:471:5: (lv_mass_4_0= ruleFLOAT )
                    // InternalDomainmodel.g:472:6: lv_mass_4_0= ruleFLOAT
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
    // InternalDomainmodel.g:498:1: entryRuleCreateDrone returns [EObject current=null] : iv_ruleCreateDrone= ruleCreateDrone EOF ;
    public final EObject entryRuleCreateDrone() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateDrone = null;


        try {
            // InternalDomainmodel.g:498:52: (iv_ruleCreateDrone= ruleCreateDrone EOF )
            // InternalDomainmodel.g:499:2: iv_ruleCreateDrone= ruleCreateDrone EOF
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
    // InternalDomainmodel.g:505:1: ruleCreateDrone returns [EObject current=null] : (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')' ) ;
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
            // InternalDomainmodel.g:511:2: ( (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')' ) )
            // InternalDomainmodel.g:512:2: (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')' )
            {
            // InternalDomainmodel.g:512:2: (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')' )
            // InternalDomainmodel.g:513:3: otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )? (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )? (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )? (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )? (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )? (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )? (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )? otherlv_17= ')'
            {
            otherlv_0=(Token)match(input,17,FOLLOW_6); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateDroneAccess().getCreateDroneKeyword_0());
            		
            // InternalDomainmodel.g:517:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:518:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:518:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:519:5: lv_name_1_0= RULE_ID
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
            		
            // InternalDomainmodel.g:539:3: (otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==18) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalDomainmodel.g:540:4: otherlv_3= 'name =' ( (lv_droneName_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,18,FOLLOW_11); 

                    				newLeafNode(otherlv_3, grammarAccess.getCreateDroneAccess().getNameKeyword_3_0());
                    			
                    // InternalDomainmodel.g:544:4: ( (lv_droneName_4_0= RULE_STRING ) )
                    // InternalDomainmodel.g:545:5: (lv_droneName_4_0= RULE_STRING )
                    {
                    // InternalDomainmodel.g:545:5: (lv_droneName_4_0= RULE_STRING )
                    // InternalDomainmodel.g:546:6: lv_droneName_4_0= RULE_STRING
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

            // InternalDomainmodel.g:563:3: (otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==16) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalDomainmodel.g:564:4: otherlv_5= 'mass =' ( (lv_mass_6_0= ruleFLOAT ) )
                    {
                    otherlv_5=(Token)match(input,16,FOLLOW_4); 

                    				newLeafNode(otherlv_5, grammarAccess.getCreateDroneAccess().getMassKeyword_4_0());
                    			
                    // InternalDomainmodel.g:568:4: ( (lv_mass_6_0= ruleFLOAT ) )
                    // InternalDomainmodel.g:569:5: (lv_mass_6_0= ruleFLOAT )
                    {
                    // InternalDomainmodel.g:569:5: (lv_mass_6_0= ruleFLOAT )
                    // InternalDomainmodel.g:570:6: lv_mass_6_0= ruleFLOAT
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

            // InternalDomainmodel.g:588:3: (otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==19) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalDomainmodel.g:589:4: otherlv_7= 'speed =' ( (lv_speed_8_0= ruleFLOAT ) )
                    {
                    otherlv_7=(Token)match(input,19,FOLLOW_4); 

                    				newLeafNode(otherlv_7, grammarAccess.getCreateDroneAccess().getSpeedKeyword_5_0());
                    			
                    // InternalDomainmodel.g:593:4: ( (lv_speed_8_0= ruleFLOAT ) )
                    // InternalDomainmodel.g:594:5: (lv_speed_8_0= ruleFLOAT )
                    {
                    // InternalDomainmodel.g:594:5: (lv_speed_8_0= ruleFLOAT )
                    // InternalDomainmodel.g:595:6: lv_speed_8_0= ruleFLOAT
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

            // InternalDomainmodel.g:613:3: (otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==20) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalDomainmodel.g:614:4: otherlv_9= 'energy =' ( (lv_energy_10_0= ruleFLOAT ) )
                    {
                    otherlv_9=(Token)match(input,20,FOLLOW_4); 

                    				newLeafNode(otherlv_9, grammarAccess.getCreateDroneAccess().getEnergyKeyword_6_0());
                    			
                    // InternalDomainmodel.g:618:4: ( (lv_energy_10_0= ruleFLOAT ) )
                    // InternalDomainmodel.g:619:5: (lv_energy_10_0= ruleFLOAT )
                    {
                    // InternalDomainmodel.g:619:5: (lv_energy_10_0= ruleFLOAT )
                    // InternalDomainmodel.g:620:6: lv_energy_10_0= ruleFLOAT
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

            // InternalDomainmodel.g:638:3: (otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) ) )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==21) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalDomainmodel.g:639:4: otherlv_11= 'start =' ( (lv_start_12_0= ruleCoordinates ) )
                    {
                    otherlv_11=(Token)match(input,21,FOLLOW_7); 

                    				newLeafNode(otherlv_11, grammarAccess.getCreateDroneAccess().getStartKeyword_7_0());
                    			
                    // InternalDomainmodel.g:643:4: ( (lv_start_12_0= ruleCoordinates ) )
                    // InternalDomainmodel.g:644:5: (lv_start_12_0= ruleCoordinates )
                    {
                    // InternalDomainmodel.g:644:5: (lv_start_12_0= ruleCoordinates )
                    // InternalDomainmodel.g:645:6: lv_start_12_0= ruleCoordinates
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

            // InternalDomainmodel.g:663:3: (otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==22) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalDomainmodel.g:664:4: otherlv_13= 'end =' ( (lv_end_14_0= ruleCoordinates ) )
                    {
                    otherlv_13=(Token)match(input,22,FOLLOW_7); 

                    				newLeafNode(otherlv_13, grammarAccess.getCreateDroneAccess().getEndKeyword_8_0());
                    			
                    // InternalDomainmodel.g:668:4: ( (lv_end_14_0= ruleCoordinates ) )
                    // InternalDomainmodel.g:669:5: (lv_end_14_0= ruleCoordinates )
                    {
                    // InternalDomainmodel.g:669:5: (lv_end_14_0= ruleCoordinates )
                    // InternalDomainmodel.g:670:6: lv_end_14_0= ruleCoordinates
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

            // InternalDomainmodel.g:688:3: (otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) ) )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==23) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalDomainmodel.g:689:4: otherlv_15= 'payload =' ( (otherlv_16= RULE_ID ) )
                    {
                    otherlv_15=(Token)match(input,23,FOLLOW_6); 

                    				newLeafNode(otherlv_15, grammarAccess.getCreateDroneAccess().getPayloadKeyword_9_0());
                    			
                    // InternalDomainmodel.g:693:4: ( (otherlv_16= RULE_ID ) )
                    // InternalDomainmodel.g:694:5: (otherlv_16= RULE_ID )
                    {
                    // InternalDomainmodel.g:694:5: (otherlv_16= RULE_ID )
                    // InternalDomainmodel.g:695:6: otherlv_16= RULE_ID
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


    // $ANTLR start "entryRuleEnvironmentDimension"
    // InternalDomainmodel.g:715:1: entryRuleEnvironmentDimension returns [String current=null] : iv_ruleEnvironmentDimension= ruleEnvironmentDimension EOF ;
    public final String entryRuleEnvironmentDimension() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEnvironmentDimension = null;


        try {
            // InternalDomainmodel.g:715:60: (iv_ruleEnvironmentDimension= ruleEnvironmentDimension EOF )
            // InternalDomainmodel.g:716:2: iv_ruleEnvironmentDimension= ruleEnvironmentDimension EOF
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
    // InternalDomainmodel.g:722:1: ruleEnvironmentDimension returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= '2D' | kw= '3D' ) ;
    public final AntlrDatatypeRuleToken ruleEnvironmentDimension() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:728:2: ( (kw= '2D' | kw= '3D' ) )
            // InternalDomainmodel.g:729:2: (kw= '2D' | kw= '3D' )
            {
            // InternalDomainmodel.g:729:2: (kw= '2D' | kw= '3D' )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==24) ) {
                alt12=1;
            }
            else if ( (LA12_0==25) ) {
                alt12=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // InternalDomainmodel.g:730:3: kw= '2D'
                    {
                    kw=(Token)match(input,24,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getEnvironmentDimensionAccess().getDKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:736:3: kw= '3D'
                    {
                    kw=(Token)match(input,25,FOLLOW_2); 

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


    // $ANTLR start "entryRuleConfigCommand"
    // InternalDomainmodel.g:745:1: entryRuleConfigCommand returns [EObject current=null] : iv_ruleConfigCommand= ruleConfigCommand EOF ;
    public final EObject entryRuleConfigCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConfigCommand = null;


        try {
            // InternalDomainmodel.g:745:54: (iv_ruleConfigCommand= ruleConfigCommand EOF )
            // InternalDomainmodel.g:746:2: iv_ruleConfigCommand= ruleConfigCommand EOF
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
    // InternalDomainmodel.g:752:1: ruleConfigCommand returns [EObject current=null] : (otherlv_0= 'config' ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) ) ;
    public final EObject ruleConfigCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        EObject lv_dimensionCommand_1_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:758:2: ( (otherlv_0= 'config' ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) ) )
            // InternalDomainmodel.g:759:2: (otherlv_0= 'config' ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) )
            {
            // InternalDomainmodel.g:759:2: (otherlv_0= 'config' ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) ) )
            // InternalDomainmodel.g:760:3: otherlv_0= 'config' ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) )
            {
            otherlv_0=(Token)match(input,26,FOLLOW_18); 

            			newLeafNode(otherlv_0, grammarAccess.getConfigCommandAccess().getConfigKeyword_0());
            		
            // InternalDomainmodel.g:764:3: ( (lv_dimensionCommand_1_0= ruleDimensionCommand ) )
            // InternalDomainmodel.g:765:4: (lv_dimensionCommand_1_0= ruleDimensionCommand )
            {
            // InternalDomainmodel.g:765:4: (lv_dimensionCommand_1_0= ruleDimensionCommand )
            // InternalDomainmodel.g:766:5: lv_dimensionCommand_1_0= ruleDimensionCommand
            {

            					newCompositeNode(grammarAccess.getConfigCommandAccess().getDimensionCommandDimensionCommandParserRuleCall_1_0());
            				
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
    // InternalDomainmodel.g:787:1: entryRuleDimensionCommand returns [EObject current=null] : iv_ruleDimensionCommand= ruleDimensionCommand EOF ;
    public final EObject entryRuleDimensionCommand() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleDimensionCommand = null;


        try {
            // InternalDomainmodel.g:787:57: (iv_ruleDimensionCommand= ruleDimensionCommand EOF )
            // InternalDomainmodel.g:788:2: iv_ruleDimensionCommand= ruleDimensionCommand EOF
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
    // InternalDomainmodel.g:794:1: ruleDimensionCommand returns [EObject current=null] : (otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) ) ) ;
    public final EObject ruleDimensionCommand() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        AntlrDatatypeRuleToken lv_dimension_1_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:800:2: ( (otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) ) ) )
            // InternalDomainmodel.g:801:2: (otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) ) )
            {
            // InternalDomainmodel.g:801:2: (otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) ) )
            // InternalDomainmodel.g:802:3: otherlv_0= 'dimension' ( (lv_dimension_1_0= ruleEnvironmentDimension ) )
            {
            otherlv_0=(Token)match(input,27,FOLLOW_19); 

            			newLeafNode(otherlv_0, grammarAccess.getDimensionCommandAccess().getDimensionKeyword_0());
            		
            // InternalDomainmodel.g:806:3: ( (lv_dimension_1_0= ruleEnvironmentDimension ) )
            // InternalDomainmodel.g:807:4: (lv_dimension_1_0= ruleEnvironmentDimension )
            {
            // InternalDomainmodel.g:807:4: (lv_dimension_1_0= ruleEnvironmentDimension )
            // InternalDomainmodel.g:808:5: lv_dimension_1_0= ruleEnvironmentDimension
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


    // $ANTLR start "entryRuleCreateObstacle"
    // InternalDomainmodel.g:829:1: entryRuleCreateObstacle returns [EObject current=null] : iv_ruleCreateObstacle= ruleCreateObstacle EOF ;
    public final EObject entryRuleCreateObstacle() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateObstacle = null;


        try {
            // InternalDomainmodel.g:829:55: (iv_ruleCreateObstacle= ruleCreateObstacle EOF )
            // InternalDomainmodel.g:830:2: iv_ruleCreateObstacle= ruleCreateObstacle EOF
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
    // InternalDomainmodel.g:836:1: ruleCreateObstacle returns [EObject current=null] : ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) ) ;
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
            // InternalDomainmodel.g:842:2: ( ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) ) )
            // InternalDomainmodel.g:843:2: ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) )
            {
            // InternalDomainmodel.g:843:2: ( (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) | (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) ) )
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==28) ) {
                int LA14_1 = input.LA(2);

                if ( (LA14_1==RULE_ID) ) {
                    int LA14_2 = input.LA(3);

                    if ( (LA14_2==11) ) {
                        alt14=1;
                    }
                    else if ( (LA14_2==29) ) {
                        alt14=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 14, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 14, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }
            switch (alt14) {
                case 1 :
                    // InternalDomainmodel.g:844:3: (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' )
                    {
                    // InternalDomainmodel.g:844:3: (otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' )
                    // InternalDomainmodel.g:845:4: otherlv_0= 'create obstacle' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')'
                    {
                    otherlv_0=(Token)match(input,28,FOLLOW_6); 

                    				newLeafNode(otherlv_0, grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_0_0());
                    			
                    // InternalDomainmodel.g:849:4: ( (lv_name_1_0= RULE_ID ) )
                    // InternalDomainmodel.g:850:5: (lv_name_1_0= RULE_ID )
                    {
                    // InternalDomainmodel.g:850:5: (lv_name_1_0= RULE_ID )
                    // InternalDomainmodel.g:851:6: lv_name_1_0= RULE_ID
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
                    			
                    // InternalDomainmodel.g:871:4: ( (lv_coordinates_3_0= ruleCoordinates ) )+
                    int cnt13=0;
                    loop13:
                    do {
                        int alt13=2;
                        int LA13_0 = input.LA(1);

                        if ( (LA13_0==11) ) {
                            alt13=1;
                        }


                        switch (alt13) {
                    	case 1 :
                    	    // InternalDomainmodel.g:872:5: (lv_coordinates_3_0= ruleCoordinates )
                    	    {
                    	    // InternalDomainmodel.g:872:5: (lv_coordinates_3_0= ruleCoordinates )
                    	    // InternalDomainmodel.g:873:6: lv_coordinates_3_0= ruleCoordinates
                    	    {

                    	    						newCompositeNode(grammarAccess.getCreateObstacleAccess().getCoordinatesCoordinatesParserRuleCall_0_3_0());
                    	    					
                    	    pushFollow(FOLLOW_20);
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
                    	    if ( cnt13 >= 1 ) break loop13;
                                EarlyExitException eee =
                                    new EarlyExitException(13, input);
                                throw eee;
                        }
                        cnt13++;
                    } while (true);

                    otherlv_4=(Token)match(input,12,FOLLOW_2); 

                    				newLeafNode(otherlv_4, grammarAccess.getCreateObstacleAccess().getRightParenthesisKeyword_0_4());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:896:3: (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) )
                    {
                    // InternalDomainmodel.g:896:3: (otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) ) )
                    // InternalDomainmodel.g:897:4: otherlv_5= 'create obstacle' ( (lv_name_6_0= RULE_ID ) ) otherlv_7= 'from' ( (lv_path_8_0= RULE_STRING ) )
                    {
                    otherlv_5=(Token)match(input,28,FOLLOW_6); 

                    				newLeafNode(otherlv_5, grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_1_0());
                    			
                    // InternalDomainmodel.g:901:4: ( (lv_name_6_0= RULE_ID ) )
                    // InternalDomainmodel.g:902:5: (lv_name_6_0= RULE_ID )
                    {
                    // InternalDomainmodel.g:902:5: (lv_name_6_0= RULE_ID )
                    // InternalDomainmodel.g:903:6: lv_name_6_0= RULE_ID
                    {
                    lv_name_6_0=(Token)match(input,RULE_ID,FOLLOW_21); 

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

                    otherlv_7=(Token)match(input,29,FOLLOW_11); 

                    				newLeafNode(otherlv_7, grammarAccess.getCreateObstacleAccess().getFromKeyword_1_2());
                    			
                    // InternalDomainmodel.g:923:4: ( (lv_path_8_0= RULE_STRING ) )
                    // InternalDomainmodel.g:924:5: (lv_path_8_0= RULE_STRING )
                    {
                    // InternalDomainmodel.g:924:5: (lv_path_8_0= RULE_STRING )
                    // InternalDomainmodel.g:925:6: lv_path_8_0= RULE_STRING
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
    // InternalDomainmodel.g:946:1: entryRuleBuildEnvironment returns [EObject current=null] : iv_ruleBuildEnvironment= ruleBuildEnvironment EOF ;
    public final EObject entryRuleBuildEnvironment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBuildEnvironment = null;


        try {
            // InternalDomainmodel.g:946:57: (iv_ruleBuildEnvironment= ruleBuildEnvironment EOF )
            // InternalDomainmodel.g:947:2: iv_ruleBuildEnvironment= ruleBuildEnvironment EOF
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
    // InternalDomainmodel.g:953:1: ruleBuildEnvironment returns [EObject current=null] : (otherlv_0= 'run environment' otherlv_1= '(' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?) ) ) otherlv_23= ')' ) ;
    public final EObject ruleBuildEnvironment() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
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
            // InternalDomainmodel.g:959:2: ( (otherlv_0= 'run environment' otherlv_1= '(' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?) ) ) otherlv_23= ')' ) )
            // InternalDomainmodel.g:960:2: (otherlv_0= 'run environment' otherlv_1= '(' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?) ) ) otherlv_23= ')' )
            {
            // InternalDomainmodel.g:960:2: (otherlv_0= 'run environment' otherlv_1= '(' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?) ) ) otherlv_23= ')' )
            // InternalDomainmodel.g:961:3: otherlv_0= 'run environment' otherlv_1= '(' ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?) ) ) otherlv_23= ')'
            {
            otherlv_0=(Token)match(input,30,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getBuildEnvironmentAccess().getRunEnvironmentKeyword_0());
            		
            otherlv_1=(Token)match(input,11,FOLLOW_22); 

            			newLeafNode(otherlv_1, grammarAccess.getBuildEnvironmentAccess().getLeftParenthesisKeyword_1());
            		
            // InternalDomainmodel.g:969:3: ( ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?) ) )
            // InternalDomainmodel.g:970:4: ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?) )
            {
            // InternalDomainmodel.g:970:4: ( ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?) )
            // InternalDomainmodel.g:971:5: ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?)
            {
             
            				  getUnorderedGroupHelper().enter(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
            				
            // InternalDomainmodel.g:974:5: ( ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?)
            // InternalDomainmodel.g:975:6: ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+ {...}?
            {
            // InternalDomainmodel.g:975:6: ( ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) ) | ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) ) | ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) ) )+
            int cnt17=0;
            loop17:
            do {
                int alt17=5;
                int LA17_0 = input.LA(1);

                if ( LA17_0 == 31 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0) ) {
                    alt17=1;
                }
                else if ( LA17_0 == 33 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1) ) {
                    alt17=2;
                }
                else if ( LA17_0 == 37 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2) ) {
                    alt17=3;
                }
                else if ( LA17_0 == 38 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3) ) {
                    alt17=4;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalDomainmodel.g:976:4: ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) )
            	    {
            	    // InternalDomainmodel.g:976:4: ({...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) ) )
            	    // InternalDomainmodel.g:977:5: {...}? => ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0)");
            	    }
            	    // InternalDomainmodel.g:977:113: ( ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) ) )
            	    // InternalDomainmodel.g:978:6: ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) )
            	    {

            	    						getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0);
            	    					
            	    // InternalDomainmodel.g:981:9: ({...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) ) )
            	    // InternalDomainmodel.g:981:10: {...}? => (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) )
            	    {
            	    if ( !((true)) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "true");
            	    }
            	    // InternalDomainmodel.g:981:19: (otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) ) )
            	    // InternalDomainmodel.g:981:20: otherlv_3= 'map' otherlv_4= '=' ( (otherlv_5= RULE_ID ) )
            	    {
            	    otherlv_3=(Token)match(input,31,FOLLOW_23); 

            	    									newLeafNode(otherlv_3, grammarAccess.getBuildEnvironmentAccess().getMapKeyword_2_0_0());
            	    								
            	    otherlv_4=(Token)match(input,32,FOLLOW_6); 

            	    									newLeafNode(otherlv_4, grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_0_1());
            	    								
            	    // InternalDomainmodel.g:989:9: ( (otherlv_5= RULE_ID ) )
            	    // InternalDomainmodel.g:990:10: (otherlv_5= RULE_ID )
            	    {
            	    // InternalDomainmodel.g:990:10: (otherlv_5= RULE_ID )
            	    // InternalDomainmodel.g:991:11: otherlv_5= RULE_ID
            	    {

            	    											if (current==null) {
            	    												current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	    											}
            	    										
            	    otherlv_5=(Token)match(input,RULE_ID,FOLLOW_24); 

            	    											newLeafNode(otherlv_5, grammarAccess.getBuildEnvironmentAccess().getMapCreateMapCrossReference_2_0_2_0());
            	    										

            	    }


            	    }


            	    }


            	    }

            	     
            	    						getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalDomainmodel.g:1008:4: ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) )
            	    {
            	    // InternalDomainmodel.g:1008:4: ({...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) ) )
            	    // InternalDomainmodel.g:1009:5: {...}? => ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1)");
            	    }
            	    // InternalDomainmodel.g:1009:113: ( ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) ) )
            	    // InternalDomainmodel.g:1010:6: ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) )
            	    {

            	    						getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1);
            	    					
            	    // InternalDomainmodel.g:1013:9: ({...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' ) )
            	    // InternalDomainmodel.g:1013:10: {...}? => (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' )
            	    {
            	    if ( !((true)) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "true");
            	    }
            	    // InternalDomainmodel.g:1013:19: (otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']' )
            	    // InternalDomainmodel.g:1013:20: otherlv_6= 'obstacles' otherlv_7= '=' otherlv_8= '[' ( (otherlv_9= RULE_ID ) ) (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )* otherlv_12= ']'
            	    {
            	    otherlv_6=(Token)match(input,33,FOLLOW_23); 

            	    									newLeafNode(otherlv_6, grammarAccess.getBuildEnvironmentAccess().getObstaclesKeyword_2_1_0());
            	    								
            	    otherlv_7=(Token)match(input,32,FOLLOW_25); 

            	    									newLeafNode(otherlv_7, grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_1_1());
            	    								
            	    otherlv_8=(Token)match(input,34,FOLLOW_6); 

            	    									newLeafNode(otherlv_8, grammarAccess.getBuildEnvironmentAccess().getLeftSquareBracketKeyword_2_1_2());
            	    								
            	    // InternalDomainmodel.g:1025:9: ( (otherlv_9= RULE_ID ) )
            	    // InternalDomainmodel.g:1026:10: (otherlv_9= RULE_ID )
            	    {
            	    // InternalDomainmodel.g:1026:10: (otherlv_9= RULE_ID )
            	    // InternalDomainmodel.g:1027:11: otherlv_9= RULE_ID
            	    {

            	    											if (current==null) {
            	    												current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	    											}
            	    										
            	    otherlv_9=(Token)match(input,RULE_ID,FOLLOW_26); 

            	    											newLeafNode(otherlv_9, grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleCrossReference_2_1_3_0());
            	    										

            	    }


            	    }

            	    // InternalDomainmodel.g:1038:9: (otherlv_10= ',' ( (otherlv_11= RULE_ID ) ) )*
            	    loop15:
            	    do {
            	        int alt15=2;
            	        int LA15_0 = input.LA(1);

            	        if ( (LA15_0==35) ) {
            	            alt15=1;
            	        }


            	        switch (alt15) {
            	    	case 1 :
            	    	    // InternalDomainmodel.g:1039:10: otherlv_10= ',' ( (otherlv_11= RULE_ID ) )
            	    	    {
            	    	    otherlv_10=(Token)match(input,35,FOLLOW_6); 

            	    	    										newLeafNode(otherlv_10, grammarAccess.getBuildEnvironmentAccess().getCommaKeyword_2_1_4_0());
            	    	    									
            	    	    // InternalDomainmodel.g:1043:10: ( (otherlv_11= RULE_ID ) )
            	    	    // InternalDomainmodel.g:1044:11: (otherlv_11= RULE_ID )
            	    	    {
            	    	    // InternalDomainmodel.g:1044:11: (otherlv_11= RULE_ID )
            	    	    // InternalDomainmodel.g:1045:12: otherlv_11= RULE_ID
            	    	    {

            	    	    												if (current==null) {
            	    	    													current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	    	    												}
            	    	    											
            	    	    otherlv_11=(Token)match(input,RULE_ID,FOLLOW_26); 

            	    	    												newLeafNode(otherlv_11, grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleCrossReference_2_1_4_1_0());
            	    	    											

            	    	    }


            	    	    }


            	    	    }
            	    	    break;

            	    	default :
            	    	    break loop15;
            	        }
            	    } while (true);

            	    otherlv_12=(Token)match(input,36,FOLLOW_24); 

            	    									newLeafNode(otherlv_12, grammarAccess.getBuildEnvironmentAccess().getRightSquareBracketKeyword_2_1_5());
            	    								

            	    }


            	    }

            	     
            	    						getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalDomainmodel.g:1067:4: ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) )
            	    {
            	    // InternalDomainmodel.g:1067:4: ({...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) ) )
            	    // InternalDomainmodel.g:1068:5: {...}? => ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2)");
            	    }
            	    // InternalDomainmodel.g:1068:113: ( ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) ) )
            	    // InternalDomainmodel.g:1069:6: ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) )
            	    {

            	    						getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2);
            	    					
            	    // InternalDomainmodel.g:1072:9: ({...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' ) )
            	    // InternalDomainmodel.g:1072:10: {...}? => (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' )
            	    {
            	    if ( !((true)) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "true");
            	    }
            	    // InternalDomainmodel.g:1072:19: (otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']' )
            	    // InternalDomainmodel.g:1072:20: otherlv_13= 'drones' otherlv_14= '=' otherlv_15= '[' ( (otherlv_16= RULE_ID ) ) (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )* otherlv_19= ']'
            	    {
            	    otherlv_13=(Token)match(input,37,FOLLOW_23); 

            	    									newLeafNode(otherlv_13, grammarAccess.getBuildEnvironmentAccess().getDronesKeyword_2_2_0());
            	    								
            	    otherlv_14=(Token)match(input,32,FOLLOW_25); 

            	    									newLeafNode(otherlv_14, grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_2_1());
            	    								
            	    otherlv_15=(Token)match(input,34,FOLLOW_6); 

            	    									newLeafNode(otherlv_15, grammarAccess.getBuildEnvironmentAccess().getLeftSquareBracketKeyword_2_2_2());
            	    								
            	    // InternalDomainmodel.g:1084:9: ( (otherlv_16= RULE_ID ) )
            	    // InternalDomainmodel.g:1085:10: (otherlv_16= RULE_ID )
            	    {
            	    // InternalDomainmodel.g:1085:10: (otherlv_16= RULE_ID )
            	    // InternalDomainmodel.g:1086:11: otherlv_16= RULE_ID
            	    {

            	    											if (current==null) {
            	    												current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	    											}
            	    										
            	    otherlv_16=(Token)match(input,RULE_ID,FOLLOW_26); 

            	    											newLeafNode(otherlv_16, grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneCrossReference_2_2_3_0());
            	    										

            	    }


            	    }

            	    // InternalDomainmodel.g:1097:9: (otherlv_17= ',' ( (otherlv_18= RULE_ID ) ) )*
            	    loop16:
            	    do {
            	        int alt16=2;
            	        int LA16_0 = input.LA(1);

            	        if ( (LA16_0==35) ) {
            	            alt16=1;
            	        }


            	        switch (alt16) {
            	    	case 1 :
            	    	    // InternalDomainmodel.g:1098:10: otherlv_17= ',' ( (otherlv_18= RULE_ID ) )
            	    	    {
            	    	    otherlv_17=(Token)match(input,35,FOLLOW_6); 

            	    	    										newLeafNode(otherlv_17, grammarAccess.getBuildEnvironmentAccess().getCommaKeyword_2_2_4_0());
            	    	    									
            	    	    // InternalDomainmodel.g:1102:10: ( (otherlv_18= RULE_ID ) )
            	    	    // InternalDomainmodel.g:1103:11: (otherlv_18= RULE_ID )
            	    	    {
            	    	    // InternalDomainmodel.g:1103:11: (otherlv_18= RULE_ID )
            	    	    // InternalDomainmodel.g:1104:12: otherlv_18= RULE_ID
            	    	    {

            	    	    												if (current==null) {
            	    	    													current = createModelElement(grammarAccess.getBuildEnvironmentRule());
            	    	    												}
            	    	    											
            	    	    otherlv_18=(Token)match(input,RULE_ID,FOLLOW_26); 

            	    	    												newLeafNode(otherlv_18, grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneCrossReference_2_2_4_1_0());
            	    	    											

            	    	    }


            	    	    }


            	    	    }
            	    	    break;

            	    	default :
            	    	    break loop16;
            	        }
            	    } while (true);

            	    otherlv_19=(Token)match(input,36,FOLLOW_24); 

            	    									newLeafNode(otherlv_19, grammarAccess.getBuildEnvironmentAccess().getRightSquareBracketKeyword_2_2_5());
            	    								

            	    }


            	    }

            	     
            	    						getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 4 :
            	    // InternalDomainmodel.g:1126:4: ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) )
            	    {
            	    // InternalDomainmodel.g:1126:4: ({...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) ) )
            	    // InternalDomainmodel.g:1127:5: {...}? => ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) )
            	    {
            	    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3)");
            	    }
            	    // InternalDomainmodel.g:1127:113: ( ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) ) )
            	    // InternalDomainmodel.g:1128:6: ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) )
            	    {

            	    						getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3);
            	    					
            	    // InternalDomainmodel.g:1131:9: ({...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) ) )
            	    // InternalDomainmodel.g:1131:10: {...}? => (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )
            	    {
            	    if ( !((true)) ) {
            	        throw new FailedPredicateException(input, "ruleBuildEnvironment", "true");
            	    }
            	    // InternalDomainmodel.g:1131:19: (otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) ) )
            	    // InternalDomainmodel.g:1131:20: otherlv_20= 'stats' otherlv_21= '=' ( (lv_stats_22_0= ruleBOOL ) )
            	    {
            	    otherlv_20=(Token)match(input,38,FOLLOW_23); 

            	    									newLeafNode(otherlv_20, grammarAccess.getBuildEnvironmentAccess().getStatsKeyword_2_3_0());
            	    								
            	    otherlv_21=(Token)match(input,32,FOLLOW_27); 

            	    									newLeafNode(otherlv_21, grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_3_1());
            	    								
            	    // InternalDomainmodel.g:1139:9: ( (lv_stats_22_0= ruleBOOL ) )
            	    // InternalDomainmodel.g:1140:10: (lv_stats_22_0= ruleBOOL )
            	    {
            	    // InternalDomainmodel.g:1140:10: (lv_stats_22_0= ruleBOOL )
            	    // InternalDomainmodel.g:1141:11: lv_stats_22_0= ruleBOOL
            	    {

            	    											newCompositeNode(grammarAccess.getBuildEnvironmentAccess().getStatsBOOLParserRuleCall_2_3_2_0());
            	    										
            	    pushFollow(FOLLOW_24);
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


            	    }

            	     
            	    						getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt17 >= 1 ) break loop17;
                        EarlyExitException eee =
                            new EarlyExitException(17, input);
                        throw eee;
                }
                cnt17++;
            } while (true);

            if ( ! getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2()) ) {
                throw new FailedPredicateException(input, "ruleBuildEnvironment", "getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2())");
            }

            }


            }

             
            				  getUnorderedGroupHelper().leave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
            				

            }

            otherlv_23=(Token)match(input,12,FOLLOW_2); 

            			newLeafNode(otherlv_23, grammarAccess.getBuildEnvironmentAccess().getRightParenthesisKeyword_3());
            		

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


    // $ANTLR start "entryRuleBOOL"
    // InternalDomainmodel.g:1180:1: entryRuleBOOL returns [String current=null] : iv_ruleBOOL= ruleBOOL EOF ;
    public final String entryRuleBOOL() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleBOOL = null;


        try {
            // InternalDomainmodel.g:1180:44: (iv_ruleBOOL= ruleBOOL EOF )
            // InternalDomainmodel.g:1181:2: iv_ruleBOOL= ruleBOOL EOF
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
    // InternalDomainmodel.g:1187:1: ruleBOOL returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'true' | kw= 'false' ) ;
    public final AntlrDatatypeRuleToken ruleBOOL() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1193:2: ( (kw= 'true' | kw= 'false' ) )
            // InternalDomainmodel.g:1194:2: (kw= 'true' | kw= 'false' )
            {
            // InternalDomainmodel.g:1194:2: (kw= 'true' | kw= 'false' )
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==39) ) {
                alt18=1;
            }
            else if ( (LA18_0==40) ) {
                alt18=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }
            switch (alt18) {
                case 1 :
                    // InternalDomainmodel.g:1195:3: kw= 'true'
                    {
                    kw=(Token)match(input,39,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBOOLAccess().getTrueKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:1201:3: kw= 'false'
                    {
                    kw=(Token)match(input,40,FOLLOW_2); 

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
    // InternalDomainmodel.g:1210:1: entryRuleFLOAT returns [String current=null] : iv_ruleFLOAT= ruleFLOAT EOF ;
    public final String entryRuleFLOAT() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleFLOAT = null;


        try {
            // InternalDomainmodel.g:1210:45: (iv_ruleFLOAT= ruleFLOAT EOF )
            // InternalDomainmodel.g:1211:2: iv_ruleFLOAT= ruleFLOAT EOF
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
    // InternalDomainmodel.g:1217:1: ruleFLOAT returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )? ) ;
    public final AntlrDatatypeRuleToken ruleFLOAT() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_INT_0=null;
        Token kw=null;
        Token this_INT_2=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:1223:2: ( (this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )? ) )
            // InternalDomainmodel.g:1224:2: (this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )? )
            {
            // InternalDomainmodel.g:1224:2: (this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )? )
            // InternalDomainmodel.g:1225:3: this_INT_0= RULE_INT (kw= '.' (this_INT_2= RULE_INT )? )?
            {
            this_INT_0=(Token)match(input,RULE_INT,FOLLOW_28); 

            			current.merge(this_INT_0);
            		

            			newLeafNode(this_INT_0, grammarAccess.getFLOATAccess().getINTTerminalRuleCall_0());
            		
            // InternalDomainmodel.g:1232:3: (kw= '.' (this_INT_2= RULE_INT )? )?
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==41) ) {
                alt20=1;
            }
            switch (alt20) {
                case 1 :
                    // InternalDomainmodel.g:1233:4: kw= '.' (this_INT_2= RULE_INT )?
                    {
                    kw=(Token)match(input,41,FOLLOW_29); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getFLOATAccess().getFullStopKeyword_1_0());
                    			
                    // InternalDomainmodel.g:1238:4: (this_INT_2= RULE_INT )?
                    int alt19=2;
                    int LA19_0 = input.LA(1);

                    if ( (LA19_0==RULE_INT) ) {
                        alt19=1;
                    }
                    switch (alt19) {
                        case 1 :
                            // InternalDomainmodel.g:1239:5: this_INT_2= RULE_INT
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

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x000000005402A002L});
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
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000003000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000001800L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000006280000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000006280001000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000001800000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000018000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000020000000002L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000000012L});

}
