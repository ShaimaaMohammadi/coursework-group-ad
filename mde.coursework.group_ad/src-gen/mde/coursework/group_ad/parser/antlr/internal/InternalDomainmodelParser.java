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
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'create map'", "'('", "'x ='", "'y ='", "'z ='", "')'", "'create drone'", "'{'", "'speed ='", "'weight ='", "'lift ='", "'energy ='", "'}'", "'create obstacles'", "'['", "','", "']'", "'create environment'", "'map ='", "'obstacles ='", "'drones ='", "'add'", "'to'", "'remove'", "'from'", "'set'", "'start'", "'x='", "'y='", "'z='", "'end'"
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
    public static final int RULE_ID=4;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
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

                if ( (LA1_0==11||LA1_0==17||LA1_0==24||LA1_0==28||LA1_0==32||LA1_0==34||LA1_0==36) ) {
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
    // InternalDomainmodel.g:107:1: ruleElement returns [EObject current=null] : (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacles_2= ruleCreateObstacles | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd ) ;
    public final EObject ruleElement() throws RecognitionException {
        EObject current = null;

        EObject this_CreateMap_0 = null;

        EObject this_CreateDrone_1 = null;

        EObject this_CreateObstacles_2 = null;

        EObject this_CreateEnvironment_3 = null;

        EObject this_AddToEnvironment_4 = null;

        EObject this_RemoveFromEnvironment_5 = null;

        EObject this_SetDroneStart_6 = null;

        EObject this_SetDroneEnd_7 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:113:2: ( (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacles_2= ruleCreateObstacles | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd ) )
            // InternalDomainmodel.g:114:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacles_2= ruleCreateObstacles | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd )
            {
            // InternalDomainmodel.g:114:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacles_2= ruleCreateObstacles | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd )
            int alt2=8;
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
                    // InternalDomainmodel.g:133:3: this_CreateObstacles_2= ruleCreateObstacles
                    {

                    			newCompositeNode(grammarAccess.getElementAccess().getCreateObstaclesParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_CreateObstacles_2=ruleCreateObstacles();

                    state._fsp--;


                    			current = this_CreateObstacles_2;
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


    // $ANTLR start "entryRuleCreateMap"
    // InternalDomainmodel.g:190:1: entryRuleCreateMap returns [EObject current=null] : iv_ruleCreateMap= ruleCreateMap EOF ;
    public final EObject entryRuleCreateMap() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateMap = null;


        try {
            // InternalDomainmodel.g:190:50: (iv_ruleCreateMap= ruleCreateMap EOF )
            // InternalDomainmodel.g:191:2: iv_ruleCreateMap= ruleCreateMap EOF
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
    // InternalDomainmodel.g:197:1: ruleCreateMap returns [EObject current=null] : (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')' ) ;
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
            // InternalDomainmodel.g:203:2: ( (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')' ) )
            // InternalDomainmodel.g:204:2: (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')' )
            {
            // InternalDomainmodel.g:204:2: (otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')' )
            // InternalDomainmodel.g:205:3: otherlv_0= 'create map' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'x =' ( (lv_x_4_0= RULE_INT ) ) otherlv_5= 'y =' ( (lv_y_6_0= RULE_INT ) ) otherlv_7= 'z =' ( (lv_z_8_0= RULE_INT ) ) otherlv_9= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateMapAccess().getCreateMapKeyword_0());
            		
            // InternalDomainmodel.g:209:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:210:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:210:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:211:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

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

            otherlv_2=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateMapAccess().getLeftParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,13,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getCreateMapAccess().getXKeyword_3());
            		
            // InternalDomainmodel.g:235:3: ( (lv_x_4_0= RULE_INT ) )
            // InternalDomainmodel.g:236:4: (lv_x_4_0= RULE_INT )
            {
            // InternalDomainmodel.g:236:4: (lv_x_4_0= RULE_INT )
            // InternalDomainmodel.g:237:5: lv_x_4_0= RULE_INT
            {
            lv_x_4_0=(Token)match(input,RULE_INT,FOLLOW_8); 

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

            otherlv_5=(Token)match(input,14,FOLLOW_7); 

            			newLeafNode(otherlv_5, grammarAccess.getCreateMapAccess().getYKeyword_5());
            		
            // InternalDomainmodel.g:257:3: ( (lv_y_6_0= RULE_INT ) )
            // InternalDomainmodel.g:258:4: (lv_y_6_0= RULE_INT )
            {
            // InternalDomainmodel.g:258:4: (lv_y_6_0= RULE_INT )
            // InternalDomainmodel.g:259:5: lv_y_6_0= RULE_INT
            {
            lv_y_6_0=(Token)match(input,RULE_INT,FOLLOW_9); 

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

            otherlv_7=(Token)match(input,15,FOLLOW_7); 

            			newLeafNode(otherlv_7, grammarAccess.getCreateMapAccess().getZKeyword_7());
            		
            // InternalDomainmodel.g:279:3: ( (lv_z_8_0= RULE_INT ) )
            // InternalDomainmodel.g:280:4: (lv_z_8_0= RULE_INT )
            {
            // InternalDomainmodel.g:280:4: (lv_z_8_0= RULE_INT )
            // InternalDomainmodel.g:281:5: lv_z_8_0= RULE_INT
            {
            lv_z_8_0=(Token)match(input,RULE_INT,FOLLOW_10); 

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

            otherlv_9=(Token)match(input,16,FOLLOW_2); 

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


    // $ANTLR start "entryRuleCreateDrone"
    // InternalDomainmodel.g:305:1: entryRuleCreateDrone returns [EObject current=null] : iv_ruleCreateDrone= ruleCreateDrone EOF ;
    public final EObject entryRuleCreateDrone() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateDrone = null;


        try {
            // InternalDomainmodel.g:305:52: (iv_ruleCreateDrone= ruleCreateDrone EOF )
            // InternalDomainmodel.g:306:2: iv_ruleCreateDrone= ruleCreateDrone EOF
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
    // InternalDomainmodel.g:312:1: ruleCreateDrone returns [EObject current=null] : (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= '}' ) ;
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


        	enterRule();

        try {
            // InternalDomainmodel.g:318:2: ( (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= '}' ) )
            // InternalDomainmodel.g:319:2: (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= '}' )
            {
            // InternalDomainmodel.g:319:2: (otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= '}' )
            // InternalDomainmodel.g:320:3: otherlv_0= 'create drone' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '{' otherlv_3= 'speed =' ( (lv_speed_4_0= RULE_INT ) ) otherlv_5= 'weight =' ( (lv_weight_6_0= RULE_INT ) ) otherlv_7= 'lift =' ( (lv_lift_8_0= RULE_INT ) ) otherlv_9= 'energy =' ( (lv_energy_10_0= RULE_INT ) ) otherlv_11= '}'
            {
            otherlv_0=(Token)match(input,17,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateDroneAccess().getCreateDroneKeyword_0());
            		
            // InternalDomainmodel.g:324:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:325:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:325:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:326:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_11); 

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

            otherlv_2=(Token)match(input,18,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateDroneAccess().getLeftCurlyBracketKeyword_2());
            		
            otherlv_3=(Token)match(input,19,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getCreateDroneAccess().getSpeedKeyword_3());
            		
            // InternalDomainmodel.g:350:3: ( (lv_speed_4_0= RULE_INT ) )
            // InternalDomainmodel.g:351:4: (lv_speed_4_0= RULE_INT )
            {
            // InternalDomainmodel.g:351:4: (lv_speed_4_0= RULE_INT )
            // InternalDomainmodel.g:352:5: lv_speed_4_0= RULE_INT
            {
            lv_speed_4_0=(Token)match(input,RULE_INT,FOLLOW_13); 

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

            otherlv_5=(Token)match(input,20,FOLLOW_7); 

            			newLeafNode(otherlv_5, grammarAccess.getCreateDroneAccess().getWeightKeyword_5());
            		
            // InternalDomainmodel.g:372:3: ( (lv_weight_6_0= RULE_INT ) )
            // InternalDomainmodel.g:373:4: (lv_weight_6_0= RULE_INT )
            {
            // InternalDomainmodel.g:373:4: (lv_weight_6_0= RULE_INT )
            // InternalDomainmodel.g:374:5: lv_weight_6_0= RULE_INT
            {
            lv_weight_6_0=(Token)match(input,RULE_INT,FOLLOW_14); 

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

            otherlv_7=(Token)match(input,21,FOLLOW_7); 

            			newLeafNode(otherlv_7, grammarAccess.getCreateDroneAccess().getLiftKeyword_7());
            		
            // InternalDomainmodel.g:394:3: ( (lv_lift_8_0= RULE_INT ) )
            // InternalDomainmodel.g:395:4: (lv_lift_8_0= RULE_INT )
            {
            // InternalDomainmodel.g:395:4: (lv_lift_8_0= RULE_INT )
            // InternalDomainmodel.g:396:5: lv_lift_8_0= RULE_INT
            {
            lv_lift_8_0=(Token)match(input,RULE_INT,FOLLOW_15); 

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

            otherlv_9=(Token)match(input,22,FOLLOW_7); 

            			newLeafNode(otherlv_9, grammarAccess.getCreateDroneAccess().getEnergyKeyword_9());
            		
            // InternalDomainmodel.g:416:3: ( (lv_energy_10_0= RULE_INT ) )
            // InternalDomainmodel.g:417:4: (lv_energy_10_0= RULE_INT )
            {
            // InternalDomainmodel.g:417:4: (lv_energy_10_0= RULE_INT )
            // InternalDomainmodel.g:418:5: lv_energy_10_0= RULE_INT
            {
            lv_energy_10_0=(Token)match(input,RULE_INT,FOLLOW_16); 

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

            otherlv_11=(Token)match(input,23,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getCreateDroneAccess().getRightCurlyBracketKeyword_11());
            		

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


    // $ANTLR start "entryRuleCreateObstacles"
    // InternalDomainmodel.g:442:1: entryRuleCreateObstacles returns [EObject current=null] : iv_ruleCreateObstacles= ruleCreateObstacles EOF ;
    public final EObject entryRuleCreateObstacles() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateObstacles = null;


        try {
            // InternalDomainmodel.g:442:56: (iv_ruleCreateObstacles= ruleCreateObstacles EOF )
            // InternalDomainmodel.g:443:2: iv_ruleCreateObstacles= ruleCreateObstacles EOF
            {
             newCompositeNode(grammarAccess.getCreateObstaclesRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCreateObstacles=ruleCreateObstacles();

            state._fsp--;

             current =iv_ruleCreateObstacles; 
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
    // $ANTLR end "entryRuleCreateObstacles"


    // $ANTLR start "ruleCreateObstacles"
    // InternalDomainmodel.g:449:1: ruleCreateObstacles returns [EObject current=null] : (otherlv_0= 'create obstacles' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) ;
    public final EObject ruleCreateObstacles() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_name_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        EObject lv_coordinates_3_0 = null;



        	enterRule();

        try {
            // InternalDomainmodel.g:455:2: ( (otherlv_0= 'create obstacles' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' ) )
            // InternalDomainmodel.g:456:2: (otherlv_0= 'create obstacles' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' )
            {
            // InternalDomainmodel.g:456:2: (otherlv_0= 'create obstacles' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')' )
            // InternalDomainmodel.g:457:3: otherlv_0= 'create obstacles' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' ( (lv_coordinates_3_0= ruleCoordinates ) )+ otherlv_4= ')'
            {
            otherlv_0=(Token)match(input,24,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateObstaclesAccess().getCreateObstaclesKeyword_0());
            		
            // InternalDomainmodel.g:461:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:462:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:462:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:463:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_name_1_0, grammarAccess.getCreateObstaclesAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateObstaclesRule());
            					}
            					setWithLastConsumed(
            						current,
            						"name",
            						lv_name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_17); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateObstaclesAccess().getLeftParenthesisKeyword_2());
            		
            // InternalDomainmodel.g:483:3: ( (lv_coordinates_3_0= ruleCoordinates ) )+
            int cnt3=0;
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==25) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalDomainmodel.g:484:4: (lv_coordinates_3_0= ruleCoordinates )
            	    {
            	    // InternalDomainmodel.g:484:4: (lv_coordinates_3_0= ruleCoordinates )
            	    // InternalDomainmodel.g:485:5: lv_coordinates_3_0= ruleCoordinates
            	    {

            	    					newCompositeNode(grammarAccess.getCreateObstaclesAccess().getCoordinatesCoordinatesParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_18);
            	    lv_coordinates_3_0=ruleCoordinates();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCreateObstaclesRule());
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
            	    if ( cnt3 >= 1 ) break loop3;
                        EarlyExitException eee =
                            new EarlyExitException(3, input);
                        throw eee;
                }
                cnt3++;
            } while (true);

            otherlv_4=(Token)match(input,16,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getCreateObstaclesAccess().getRightParenthesisKeyword_4());
            		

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
    // $ANTLR end "ruleCreateObstacles"


    // $ANTLR start "entryRuleCoordinates"
    // InternalDomainmodel.g:510:1: entryRuleCoordinates returns [EObject current=null] : iv_ruleCoordinates= ruleCoordinates EOF ;
    public final EObject entryRuleCoordinates() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCoordinates = null;


        try {
            // InternalDomainmodel.g:510:52: (iv_ruleCoordinates= ruleCoordinates EOF )
            // InternalDomainmodel.g:511:2: iv_ruleCoordinates= ruleCoordinates EOF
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
    // InternalDomainmodel.g:517:1: ruleCoordinates returns [EObject current=null] : (otherlv_0= '[' ( (lv_x_1_0= RULE_INT ) ) otherlv_2= ',' ( (lv_y_3_0= RULE_INT ) ) otherlv_4= ',' ( (lv_z_5_0= RULE_INT ) ) otherlv_6= ']' ) ;
    public final EObject ruleCoordinates() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_x_1_0=null;
        Token otherlv_2=null;
        Token lv_y_3_0=null;
        Token otherlv_4=null;
        Token lv_z_5_0=null;
        Token otherlv_6=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:523:2: ( (otherlv_0= '[' ( (lv_x_1_0= RULE_INT ) ) otherlv_2= ',' ( (lv_y_3_0= RULE_INT ) ) otherlv_4= ',' ( (lv_z_5_0= RULE_INT ) ) otherlv_6= ']' ) )
            // InternalDomainmodel.g:524:2: (otherlv_0= '[' ( (lv_x_1_0= RULE_INT ) ) otherlv_2= ',' ( (lv_y_3_0= RULE_INT ) ) otherlv_4= ',' ( (lv_z_5_0= RULE_INT ) ) otherlv_6= ']' )
            {
            // InternalDomainmodel.g:524:2: (otherlv_0= '[' ( (lv_x_1_0= RULE_INT ) ) otherlv_2= ',' ( (lv_y_3_0= RULE_INT ) ) otherlv_4= ',' ( (lv_z_5_0= RULE_INT ) ) otherlv_6= ']' )
            // InternalDomainmodel.g:525:3: otherlv_0= '[' ( (lv_x_1_0= RULE_INT ) ) otherlv_2= ',' ( (lv_y_3_0= RULE_INT ) ) otherlv_4= ',' ( (lv_z_5_0= RULE_INT ) ) otherlv_6= ']'
            {
            otherlv_0=(Token)match(input,25,FOLLOW_7); 

            			newLeafNode(otherlv_0, grammarAccess.getCoordinatesAccess().getLeftSquareBracketKeyword_0());
            		
            // InternalDomainmodel.g:529:3: ( (lv_x_1_0= RULE_INT ) )
            // InternalDomainmodel.g:530:4: (lv_x_1_0= RULE_INT )
            {
            // InternalDomainmodel.g:530:4: (lv_x_1_0= RULE_INT )
            // InternalDomainmodel.g:531:5: lv_x_1_0= RULE_INT
            {
            lv_x_1_0=(Token)match(input,RULE_INT,FOLLOW_19); 

            					newLeafNode(lv_x_1_0, grammarAccess.getCoordinatesAccess().getXINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCoordinatesRule());
            					}
            					setWithLastConsumed(
            						current,
            						"x",
            						lv_x_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_2=(Token)match(input,26,FOLLOW_7); 

            			newLeafNode(otherlv_2, grammarAccess.getCoordinatesAccess().getCommaKeyword_2());
            		
            // InternalDomainmodel.g:551:3: ( (lv_y_3_0= RULE_INT ) )
            // InternalDomainmodel.g:552:4: (lv_y_3_0= RULE_INT )
            {
            // InternalDomainmodel.g:552:4: (lv_y_3_0= RULE_INT )
            // InternalDomainmodel.g:553:5: lv_y_3_0= RULE_INT
            {
            lv_y_3_0=(Token)match(input,RULE_INT,FOLLOW_19); 

            					newLeafNode(lv_y_3_0, grammarAccess.getCoordinatesAccess().getYINTTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCoordinatesRule());
            					}
            					setWithLastConsumed(
            						current,
            						"y",
            						lv_y_3_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_4=(Token)match(input,26,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getCoordinatesAccess().getCommaKeyword_4());
            		
            // InternalDomainmodel.g:573:3: ( (lv_z_5_0= RULE_INT ) )
            // InternalDomainmodel.g:574:4: (lv_z_5_0= RULE_INT )
            {
            // InternalDomainmodel.g:574:4: (lv_z_5_0= RULE_INT )
            // InternalDomainmodel.g:575:5: lv_z_5_0= RULE_INT
            {
            lv_z_5_0=(Token)match(input,RULE_INT,FOLLOW_20); 

            					newLeafNode(lv_z_5_0, grammarAccess.getCoordinatesAccess().getZINTTerminalRuleCall_5_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCoordinatesRule());
            					}
            					setWithLastConsumed(
            						current,
            						"z",
            						lv_z_5_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            otherlv_6=(Token)match(input,27,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getCoordinatesAccess().getRightSquareBracketKeyword_6());
            		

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


    // $ANTLR start "entryRuleCreateEnvironment"
    // InternalDomainmodel.g:599:1: entryRuleCreateEnvironment returns [EObject current=null] : iv_ruleCreateEnvironment= ruleCreateEnvironment EOF ;
    public final EObject entryRuleCreateEnvironment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCreateEnvironment = null;


        try {
            // InternalDomainmodel.g:599:58: (iv_ruleCreateEnvironment= ruleCreateEnvironment EOF )
            // InternalDomainmodel.g:600:2: iv_ruleCreateEnvironment= ruleCreateEnvironment EOF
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
    // InternalDomainmodel.g:606:1: ruleCreateEnvironment returns [EObject current=null] : (otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')' ) ;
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
            // InternalDomainmodel.g:612:2: ( (otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')' ) )
            // InternalDomainmodel.g:613:2: (otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')' )
            {
            // InternalDomainmodel.g:613:2: (otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')' )
            // InternalDomainmodel.g:614:3: otherlv_0= 'create environment' ( (lv_name_1_0= RULE_ID ) ) otherlv_2= '(' otherlv_3= 'map =' ( (otherlv_4= RULE_ID ) ) otherlv_5= 'obstacles =' otherlv_6= '[' ( (otherlv_7= RULE_ID ) ) otherlv_8= ']' otherlv_9= 'drones =' otherlv_10= '[' ( (otherlv_11= RULE_ID ) ) otherlv_12= ']' otherlv_13= ')'
            {
            otherlv_0=(Token)match(input,28,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getCreateEnvironmentAccess().getCreateEnvironmentKeyword_0());
            		
            // InternalDomainmodel.g:618:3: ( (lv_name_1_0= RULE_ID ) )
            // InternalDomainmodel.g:619:4: (lv_name_1_0= RULE_ID )
            {
            // InternalDomainmodel.g:619:4: (lv_name_1_0= RULE_ID )
            // InternalDomainmodel.g:620:5: lv_name_1_0= RULE_ID
            {
            lv_name_1_0=(Token)match(input,RULE_ID,FOLLOW_5); 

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

            otherlv_2=(Token)match(input,12,FOLLOW_21); 

            			newLeafNode(otherlv_2, grammarAccess.getCreateEnvironmentAccess().getLeftParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,29,FOLLOW_4); 

            			newLeafNode(otherlv_3, grammarAccess.getCreateEnvironmentAccess().getMapKeyword_3());
            		
            // InternalDomainmodel.g:644:3: ( (otherlv_4= RULE_ID ) )
            // InternalDomainmodel.g:645:4: (otherlv_4= RULE_ID )
            {
            // InternalDomainmodel.g:645:4: (otherlv_4= RULE_ID )
            // InternalDomainmodel.g:646:5: otherlv_4= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateEnvironmentRule());
            					}
            				
            otherlv_4=(Token)match(input,RULE_ID,FOLLOW_22); 

            					newLeafNode(otherlv_4, grammarAccess.getCreateEnvironmentAccess().getMapCreateMapCrossReference_4_0());
            				

            }


            }

            otherlv_5=(Token)match(input,30,FOLLOW_17); 

            			newLeafNode(otherlv_5, grammarAccess.getCreateEnvironmentAccess().getObstaclesKeyword_5());
            		
            otherlv_6=(Token)match(input,25,FOLLOW_4); 

            			newLeafNode(otherlv_6, grammarAccess.getCreateEnvironmentAccess().getLeftSquareBracketKeyword_6());
            		
            // InternalDomainmodel.g:665:3: ( (otherlv_7= RULE_ID ) )
            // InternalDomainmodel.g:666:4: (otherlv_7= RULE_ID )
            {
            // InternalDomainmodel.g:666:4: (otherlv_7= RULE_ID )
            // InternalDomainmodel.g:667:5: otherlv_7= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateEnvironmentRule());
            					}
            				
            otherlv_7=(Token)match(input,RULE_ID,FOLLOW_20); 

            					newLeafNode(otherlv_7, grammarAccess.getCreateEnvironmentAccess().getObstaclesCreateObstaclesCrossReference_7_0());
            				

            }


            }

            otherlv_8=(Token)match(input,27,FOLLOW_23); 

            			newLeafNode(otherlv_8, grammarAccess.getCreateEnvironmentAccess().getRightSquareBracketKeyword_8());
            		
            otherlv_9=(Token)match(input,31,FOLLOW_17); 

            			newLeafNode(otherlv_9, grammarAccess.getCreateEnvironmentAccess().getDronesKeyword_9());
            		
            otherlv_10=(Token)match(input,25,FOLLOW_4); 

            			newLeafNode(otherlv_10, grammarAccess.getCreateEnvironmentAccess().getLeftSquareBracketKeyword_10());
            		
            // InternalDomainmodel.g:690:3: ( (otherlv_11= RULE_ID ) )
            // InternalDomainmodel.g:691:4: (otherlv_11= RULE_ID )
            {
            // InternalDomainmodel.g:691:4: (otherlv_11= RULE_ID )
            // InternalDomainmodel.g:692:5: otherlv_11= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCreateEnvironmentRule());
            					}
            				
            otherlv_11=(Token)match(input,RULE_ID,FOLLOW_20); 

            					newLeafNode(otherlv_11, grammarAccess.getCreateEnvironmentAccess().getDronesCreateDroneCrossReference_11_0());
            				

            }


            }

            otherlv_12=(Token)match(input,27,FOLLOW_10); 

            			newLeafNode(otherlv_12, grammarAccess.getCreateEnvironmentAccess().getRightSquareBracketKeyword_12());
            		
            otherlv_13=(Token)match(input,16,FOLLOW_2); 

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
    // InternalDomainmodel.g:715:1: entryRuleAddToEnvironment returns [EObject current=null] : iv_ruleAddToEnvironment= ruleAddToEnvironment EOF ;
    public final EObject entryRuleAddToEnvironment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAddToEnvironment = null;


        try {
            // InternalDomainmodel.g:715:57: (iv_ruleAddToEnvironment= ruleAddToEnvironment EOF )
            // InternalDomainmodel.g:716:2: iv_ruleAddToEnvironment= ruleAddToEnvironment EOF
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
    // InternalDomainmodel.g:722:1: ruleAddToEnvironment returns [EObject current=null] : (otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) ) ;
    public final EObject ruleAddToEnvironment() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:728:2: ( (otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) ) )
            // InternalDomainmodel.g:729:2: (otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) )
            {
            // InternalDomainmodel.g:729:2: (otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) ) )
            // InternalDomainmodel.g:730:3: otherlv_0= 'add' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'to' ( (otherlv_3= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,32,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getAddToEnvironmentAccess().getAddKeyword_0());
            		
            // InternalDomainmodel.g:734:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:735:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:735:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:736:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getAddToEnvironmentRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_24); 

            					newLeafNode(otherlv_1, grammarAccess.getAddToEnvironmentAccess().getElementElementCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,33,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getAddToEnvironmentAccess().getToKeyword_2());
            		
            // InternalDomainmodel.g:751:3: ( (otherlv_3= RULE_ID ) )
            // InternalDomainmodel.g:752:4: (otherlv_3= RULE_ID )
            {
            // InternalDomainmodel.g:752:4: (otherlv_3= RULE_ID )
            // InternalDomainmodel.g:753:5: otherlv_3= RULE_ID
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
    // InternalDomainmodel.g:768:1: entryRuleRemoveFromEnvironment returns [EObject current=null] : iv_ruleRemoveFromEnvironment= ruleRemoveFromEnvironment EOF ;
    public final EObject entryRuleRemoveFromEnvironment() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRemoveFromEnvironment = null;


        try {
            // InternalDomainmodel.g:768:62: (iv_ruleRemoveFromEnvironment= ruleRemoveFromEnvironment EOF )
            // InternalDomainmodel.g:769:2: iv_ruleRemoveFromEnvironment= ruleRemoveFromEnvironment EOF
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
    // InternalDomainmodel.g:775:1: ruleRemoveFromEnvironment returns [EObject current=null] : (otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) ) ) ;
    public final EObject ruleRemoveFromEnvironment() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalDomainmodel.g:781:2: ( (otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) ) ) )
            // InternalDomainmodel.g:782:2: (otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) ) )
            {
            // InternalDomainmodel.g:782:2: (otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) ) )
            // InternalDomainmodel.g:783:3: otherlv_0= 'remove' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'from' ( (otherlv_3= RULE_ID ) )
            {
            otherlv_0=(Token)match(input,34,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getRemoveFromEnvironmentAccess().getRemoveKeyword_0());
            		
            // InternalDomainmodel.g:787:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:788:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:788:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:789:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getRemoveFromEnvironmentRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_25); 

            					newLeafNode(otherlv_1, grammarAccess.getRemoveFromEnvironmentAccess().getElementElementCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,35,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getRemoveFromEnvironmentAccess().getFromKeyword_2());
            		
            // InternalDomainmodel.g:804:3: ( (otherlv_3= RULE_ID ) )
            // InternalDomainmodel.g:805:4: (otherlv_3= RULE_ID )
            {
            // InternalDomainmodel.g:805:4: (otherlv_3= RULE_ID )
            // InternalDomainmodel.g:806:5: otherlv_3= RULE_ID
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
    // InternalDomainmodel.g:821:1: entryRuleSetDroneStart returns [EObject current=null] : iv_ruleSetDroneStart= ruleSetDroneStart EOF ;
    public final EObject entryRuleSetDroneStart() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSetDroneStart = null;


        try {
            // InternalDomainmodel.g:821:54: (iv_ruleSetDroneStart= ruleSetDroneStart EOF )
            // InternalDomainmodel.g:822:2: iv_ruleSetDroneStart= ruleSetDroneStart EOF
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
    // InternalDomainmodel.g:828:1: ruleSetDroneStart returns [EObject current=null] : (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' ) ;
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
            // InternalDomainmodel.g:834:2: ( (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' ) )
            // InternalDomainmodel.g:835:2: (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' )
            {
            // InternalDomainmodel.g:835:2: (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' )
            // InternalDomainmodel.g:836:3: otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'start' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')'
            {
            otherlv_0=(Token)match(input,36,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getSetDroneStartAccess().getSetKeyword_0());
            		
            // InternalDomainmodel.g:840:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:841:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:841:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:842:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneStartRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_26); 

            					newLeafNode(otherlv_1, grammarAccess.getSetDroneStartAccess().getDroneCreateDroneCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,37,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getSetDroneStartAccess().getStartKeyword_2());
            		
            otherlv_3=(Token)match(input,12,FOLLOW_27); 

            			newLeafNode(otherlv_3, grammarAccess.getSetDroneStartAccess().getLeftParenthesisKeyword_3());
            		
            otherlv_4=(Token)match(input,38,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getSetDroneStartAccess().getXKeyword_4());
            		
            // InternalDomainmodel.g:865:3: ( (lv_x_5_0= RULE_INT ) )
            // InternalDomainmodel.g:866:4: (lv_x_5_0= RULE_INT )
            {
            // InternalDomainmodel.g:866:4: (lv_x_5_0= RULE_INT )
            // InternalDomainmodel.g:867:5: lv_x_5_0= RULE_INT
            {
            lv_x_5_0=(Token)match(input,RULE_INT,FOLLOW_28); 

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

            otherlv_6=(Token)match(input,39,FOLLOW_7); 

            			newLeafNode(otherlv_6, grammarAccess.getSetDroneStartAccess().getYKeyword_6());
            		
            // InternalDomainmodel.g:887:3: ( (lv_y_7_0= RULE_INT ) )
            // InternalDomainmodel.g:888:4: (lv_y_7_0= RULE_INT )
            {
            // InternalDomainmodel.g:888:4: (lv_y_7_0= RULE_INT )
            // InternalDomainmodel.g:889:5: lv_y_7_0= RULE_INT
            {
            lv_y_7_0=(Token)match(input,RULE_INT,FOLLOW_29); 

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

            otherlv_8=(Token)match(input,40,FOLLOW_7); 

            			newLeafNode(otherlv_8, grammarAccess.getSetDroneStartAccess().getZKeyword_8());
            		
            // InternalDomainmodel.g:909:3: ( (lv_z_9_0= RULE_INT ) )
            // InternalDomainmodel.g:910:4: (lv_z_9_0= RULE_INT )
            {
            // InternalDomainmodel.g:910:4: (lv_z_9_0= RULE_INT )
            // InternalDomainmodel.g:911:5: lv_z_9_0= RULE_INT
            {
            lv_z_9_0=(Token)match(input,RULE_INT,FOLLOW_10); 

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

            otherlv_10=(Token)match(input,16,FOLLOW_2); 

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
    // InternalDomainmodel.g:935:1: entryRuleSetDroneEnd returns [EObject current=null] : iv_ruleSetDroneEnd= ruleSetDroneEnd EOF ;
    public final EObject entryRuleSetDroneEnd() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSetDroneEnd = null;


        try {
            // InternalDomainmodel.g:935:52: (iv_ruleSetDroneEnd= ruleSetDroneEnd EOF )
            // InternalDomainmodel.g:936:2: iv_ruleSetDroneEnd= ruleSetDroneEnd EOF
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
    // InternalDomainmodel.g:942:1: ruleSetDroneEnd returns [EObject current=null] : (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' ) ;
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
            // InternalDomainmodel.g:948:2: ( (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' ) )
            // InternalDomainmodel.g:949:2: (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' )
            {
            // InternalDomainmodel.g:949:2: (otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')' )
            // InternalDomainmodel.g:950:3: otherlv_0= 'set' ( (otherlv_1= RULE_ID ) ) otherlv_2= 'end' otherlv_3= '(' otherlv_4= 'x=' ( (lv_x_5_0= RULE_INT ) ) otherlv_6= 'y=' ( (lv_y_7_0= RULE_INT ) ) otherlv_8= 'z=' ( (lv_z_9_0= RULE_INT ) ) otherlv_10= ')'
            {
            otherlv_0=(Token)match(input,36,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getSetDroneEndAccess().getSetKeyword_0());
            		
            // InternalDomainmodel.g:954:3: ( (otherlv_1= RULE_ID ) )
            // InternalDomainmodel.g:955:4: (otherlv_1= RULE_ID )
            {
            // InternalDomainmodel.g:955:4: (otherlv_1= RULE_ID )
            // InternalDomainmodel.g:956:5: otherlv_1= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSetDroneEndRule());
            					}
            				
            otherlv_1=(Token)match(input,RULE_ID,FOLLOW_30); 

            					newLeafNode(otherlv_1, grammarAccess.getSetDroneEndAccess().getDroneCreateDroneCrossReference_1_0());
            				

            }


            }

            otherlv_2=(Token)match(input,41,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getSetDroneEndAccess().getEndKeyword_2());
            		
            otherlv_3=(Token)match(input,12,FOLLOW_27); 

            			newLeafNode(otherlv_3, grammarAccess.getSetDroneEndAccess().getLeftParenthesisKeyword_3());
            		
            otherlv_4=(Token)match(input,38,FOLLOW_7); 

            			newLeafNode(otherlv_4, grammarAccess.getSetDroneEndAccess().getXKeyword_4());
            		
            // InternalDomainmodel.g:979:3: ( (lv_x_5_0= RULE_INT ) )
            // InternalDomainmodel.g:980:4: (lv_x_5_0= RULE_INT )
            {
            // InternalDomainmodel.g:980:4: (lv_x_5_0= RULE_INT )
            // InternalDomainmodel.g:981:5: lv_x_5_0= RULE_INT
            {
            lv_x_5_0=(Token)match(input,RULE_INT,FOLLOW_28); 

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

            otherlv_6=(Token)match(input,39,FOLLOW_7); 

            			newLeafNode(otherlv_6, grammarAccess.getSetDroneEndAccess().getYKeyword_6());
            		
            // InternalDomainmodel.g:1001:3: ( (lv_y_7_0= RULE_INT ) )
            // InternalDomainmodel.g:1002:4: (lv_y_7_0= RULE_INT )
            {
            // InternalDomainmodel.g:1002:4: (lv_y_7_0= RULE_INT )
            // InternalDomainmodel.g:1003:5: lv_y_7_0= RULE_INT
            {
            lv_y_7_0=(Token)match(input,RULE_INT,FOLLOW_29); 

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

            otherlv_8=(Token)match(input,40,FOLLOW_7); 

            			newLeafNode(otherlv_8, grammarAccess.getSetDroneEndAccess().getZKeyword_8());
            		
            // InternalDomainmodel.g:1023:3: ( (lv_z_9_0= RULE_INT ) )
            // InternalDomainmodel.g:1024:4: (lv_z_9_0= RULE_INT )
            {
            // InternalDomainmodel.g:1024:4: (lv_z_9_0= RULE_INT )
            // InternalDomainmodel.g:1025:5: lv_z_9_0= RULE_INT
            {
            lv_z_9_0=(Token)match(input,RULE_INT,FOLLOW_10); 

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

            otherlv_10=(Token)match(input,16,FOLLOW_2); 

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

    // Delegated rules


    protected DFA2 dfa2 = new DFA2(this);
    static final String dfa_1s = "\13\uffff";
    static final String dfa_2s = "\1\13\6\uffff\1\4\1\45\2\uffff";
    static final String dfa_3s = "\1\44\6\uffff\1\4\1\51\2\uffff";
    static final String dfa_4s = "\1\uffff\1\1\1\2\1\3\1\4\1\5\1\6\2\uffff\1\10\1\7";
    static final String dfa_5s = "\13\uffff}>";
    static final String[] dfa_6s = {
            "\1\1\5\uffff\1\2\6\uffff\1\3\3\uffff\1\4\3\uffff\1\5\1\uffff\1\6\1\uffff\1\7",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\10",
            "\1\12\3\uffff\1\11",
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
            return "114:2: (this_CreateMap_0= ruleCreateMap | this_CreateDrone_1= ruleCreateDrone | this_CreateObstacles_2= ruleCreateObstacles | this_CreateEnvironment_3= ruleCreateEnvironment | this_AddToEnvironment_4= ruleAddToEnvironment | this_RemoveFromEnvironment_5= ruleRemoveFromEnvironment | this_SetDroneStart_6= ruleSetDroneStart | this_SetDroneEnd_7= ruleSetDroneEnd )";
        }
    }
 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000001511020802L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000002010000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000002000000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000008000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000010000000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000020000000000L});

}