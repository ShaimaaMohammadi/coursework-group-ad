package mde.coursework.group_ad.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import mde.coursework.group_ad.services.DomainmodelGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalDomainmodelParser extends AbstractInternalContentAssistParser {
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

    	public void setGrammarAccess(DomainmodelGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleDomainModel"
    // InternalDomainmodel.g:53:1: entryRuleDomainModel : ruleDomainModel EOF ;
    public final void entryRuleDomainModel() throws RecognitionException {
        try {
            // InternalDomainmodel.g:54:1: ( ruleDomainModel EOF )
            // InternalDomainmodel.g:55:1: ruleDomainModel EOF
            {
             before(grammarAccess.getDomainModelRule()); 
            pushFollow(FOLLOW_1);
            ruleDomainModel();

            state._fsp--;

             after(grammarAccess.getDomainModelRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleDomainModel"


    // $ANTLR start "ruleDomainModel"
    // InternalDomainmodel.g:62:1: ruleDomainModel : ( ( rule__DomainModel__ElementsAssignment )* ) ;
    public final void ruleDomainModel() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:66:2: ( ( ( rule__DomainModel__ElementsAssignment )* ) )
            // InternalDomainmodel.g:67:2: ( ( rule__DomainModel__ElementsAssignment )* )
            {
            // InternalDomainmodel.g:67:2: ( ( rule__DomainModel__ElementsAssignment )* )
            // InternalDomainmodel.g:68:3: ( rule__DomainModel__ElementsAssignment )*
            {
             before(grammarAccess.getDomainModelAccess().getElementsAssignment()); 
            // InternalDomainmodel.g:69:3: ( rule__DomainModel__ElementsAssignment )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==11||LA1_0==17||LA1_0==24||LA1_0==28||LA1_0==32||LA1_0==34||LA1_0==36) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalDomainmodel.g:69:4: rule__DomainModel__ElementsAssignment
            	    {
            	    pushFollow(FOLLOW_3);
            	    rule__DomainModel__ElementsAssignment();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

             after(grammarAccess.getDomainModelAccess().getElementsAssignment()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleDomainModel"


    // $ANTLR start "entryRuleElement"
    // InternalDomainmodel.g:78:1: entryRuleElement : ruleElement EOF ;
    public final void entryRuleElement() throws RecognitionException {
        try {
            // InternalDomainmodel.g:79:1: ( ruleElement EOF )
            // InternalDomainmodel.g:80:1: ruleElement EOF
            {
             before(grammarAccess.getElementRule()); 
            pushFollow(FOLLOW_1);
            ruleElement();

            state._fsp--;

             after(grammarAccess.getElementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleElement"


    // $ANTLR start "ruleElement"
    // InternalDomainmodel.g:87:1: ruleElement : ( ( rule__Element__Alternatives ) ) ;
    public final void ruleElement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:91:2: ( ( ( rule__Element__Alternatives ) ) )
            // InternalDomainmodel.g:92:2: ( ( rule__Element__Alternatives ) )
            {
            // InternalDomainmodel.g:92:2: ( ( rule__Element__Alternatives ) )
            // InternalDomainmodel.g:93:3: ( rule__Element__Alternatives )
            {
             before(grammarAccess.getElementAccess().getAlternatives()); 
            // InternalDomainmodel.g:94:3: ( rule__Element__Alternatives )
            // InternalDomainmodel.g:94:4: rule__Element__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Element__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getElementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleElement"


    // $ANTLR start "entryRuleCreateMap"
    // InternalDomainmodel.g:103:1: entryRuleCreateMap : ruleCreateMap EOF ;
    public final void entryRuleCreateMap() throws RecognitionException {
        try {
            // InternalDomainmodel.g:104:1: ( ruleCreateMap EOF )
            // InternalDomainmodel.g:105:1: ruleCreateMap EOF
            {
             before(grammarAccess.getCreateMapRule()); 
            pushFollow(FOLLOW_1);
            ruleCreateMap();

            state._fsp--;

             after(grammarAccess.getCreateMapRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCreateMap"


    // $ANTLR start "ruleCreateMap"
    // InternalDomainmodel.g:112:1: ruleCreateMap : ( ( rule__CreateMap__Group__0 ) ) ;
    public final void ruleCreateMap() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:116:2: ( ( ( rule__CreateMap__Group__0 ) ) )
            // InternalDomainmodel.g:117:2: ( ( rule__CreateMap__Group__0 ) )
            {
            // InternalDomainmodel.g:117:2: ( ( rule__CreateMap__Group__0 ) )
            // InternalDomainmodel.g:118:3: ( rule__CreateMap__Group__0 )
            {
             before(grammarAccess.getCreateMapAccess().getGroup()); 
            // InternalDomainmodel.g:119:3: ( rule__CreateMap__Group__0 )
            // InternalDomainmodel.g:119:4: rule__CreateMap__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCreateMapAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCreateMap"


    // $ANTLR start "entryRuleCreateDrone"
    // InternalDomainmodel.g:128:1: entryRuleCreateDrone : ruleCreateDrone EOF ;
    public final void entryRuleCreateDrone() throws RecognitionException {
        try {
            // InternalDomainmodel.g:129:1: ( ruleCreateDrone EOF )
            // InternalDomainmodel.g:130:1: ruleCreateDrone EOF
            {
             before(grammarAccess.getCreateDroneRule()); 
            pushFollow(FOLLOW_1);
            ruleCreateDrone();

            state._fsp--;

             after(grammarAccess.getCreateDroneRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCreateDrone"


    // $ANTLR start "ruleCreateDrone"
    // InternalDomainmodel.g:137:1: ruleCreateDrone : ( ( rule__CreateDrone__Group__0 ) ) ;
    public final void ruleCreateDrone() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:141:2: ( ( ( rule__CreateDrone__Group__0 ) ) )
            // InternalDomainmodel.g:142:2: ( ( rule__CreateDrone__Group__0 ) )
            {
            // InternalDomainmodel.g:142:2: ( ( rule__CreateDrone__Group__0 ) )
            // InternalDomainmodel.g:143:3: ( rule__CreateDrone__Group__0 )
            {
             before(grammarAccess.getCreateDroneAccess().getGroup()); 
            // InternalDomainmodel.g:144:3: ( rule__CreateDrone__Group__0 )
            // InternalDomainmodel.g:144:4: rule__CreateDrone__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCreateDrone"


    // $ANTLR start "entryRuleCreateObstacles"
    // InternalDomainmodel.g:153:1: entryRuleCreateObstacles : ruleCreateObstacles EOF ;
    public final void entryRuleCreateObstacles() throws RecognitionException {
        try {
            // InternalDomainmodel.g:154:1: ( ruleCreateObstacles EOF )
            // InternalDomainmodel.g:155:1: ruleCreateObstacles EOF
            {
             before(grammarAccess.getCreateObstaclesRule()); 
            pushFollow(FOLLOW_1);
            ruleCreateObstacles();

            state._fsp--;

             after(grammarAccess.getCreateObstaclesRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCreateObstacles"


    // $ANTLR start "ruleCreateObstacles"
    // InternalDomainmodel.g:162:1: ruleCreateObstacles : ( ( rule__CreateObstacles__Group__0 ) ) ;
    public final void ruleCreateObstacles() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:166:2: ( ( ( rule__CreateObstacles__Group__0 ) ) )
            // InternalDomainmodel.g:167:2: ( ( rule__CreateObstacles__Group__0 ) )
            {
            // InternalDomainmodel.g:167:2: ( ( rule__CreateObstacles__Group__0 ) )
            // InternalDomainmodel.g:168:3: ( rule__CreateObstacles__Group__0 )
            {
             before(grammarAccess.getCreateObstaclesAccess().getGroup()); 
            // InternalDomainmodel.g:169:3: ( rule__CreateObstacles__Group__0 )
            // InternalDomainmodel.g:169:4: rule__CreateObstacles__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacles__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCreateObstaclesAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCreateObstacles"


    // $ANTLR start "entryRuleCoordinates"
    // InternalDomainmodel.g:178:1: entryRuleCoordinates : ruleCoordinates EOF ;
    public final void entryRuleCoordinates() throws RecognitionException {
        try {
            // InternalDomainmodel.g:179:1: ( ruleCoordinates EOF )
            // InternalDomainmodel.g:180:1: ruleCoordinates EOF
            {
             before(grammarAccess.getCoordinatesRule()); 
            pushFollow(FOLLOW_1);
            ruleCoordinates();

            state._fsp--;

             after(grammarAccess.getCoordinatesRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCoordinates"


    // $ANTLR start "ruleCoordinates"
    // InternalDomainmodel.g:187:1: ruleCoordinates : ( ( rule__Coordinates__Group__0 ) ) ;
    public final void ruleCoordinates() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:191:2: ( ( ( rule__Coordinates__Group__0 ) ) )
            // InternalDomainmodel.g:192:2: ( ( rule__Coordinates__Group__0 ) )
            {
            // InternalDomainmodel.g:192:2: ( ( rule__Coordinates__Group__0 ) )
            // InternalDomainmodel.g:193:3: ( rule__Coordinates__Group__0 )
            {
             before(grammarAccess.getCoordinatesAccess().getGroup()); 
            // InternalDomainmodel.g:194:3: ( rule__Coordinates__Group__0 )
            // InternalDomainmodel.g:194:4: rule__Coordinates__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCoordinatesAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCoordinates"


    // $ANTLR start "entryRuleCreateEnvironment"
    // InternalDomainmodel.g:203:1: entryRuleCreateEnvironment : ruleCreateEnvironment EOF ;
    public final void entryRuleCreateEnvironment() throws RecognitionException {
        try {
            // InternalDomainmodel.g:204:1: ( ruleCreateEnvironment EOF )
            // InternalDomainmodel.g:205:1: ruleCreateEnvironment EOF
            {
             before(grammarAccess.getCreateEnvironmentRule()); 
            pushFollow(FOLLOW_1);
            ruleCreateEnvironment();

            state._fsp--;

             after(grammarAccess.getCreateEnvironmentRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCreateEnvironment"


    // $ANTLR start "ruleCreateEnvironment"
    // InternalDomainmodel.g:212:1: ruleCreateEnvironment : ( ( rule__CreateEnvironment__Group__0 ) ) ;
    public final void ruleCreateEnvironment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:216:2: ( ( ( rule__CreateEnvironment__Group__0 ) ) )
            // InternalDomainmodel.g:217:2: ( ( rule__CreateEnvironment__Group__0 ) )
            {
            // InternalDomainmodel.g:217:2: ( ( rule__CreateEnvironment__Group__0 ) )
            // InternalDomainmodel.g:218:3: ( rule__CreateEnvironment__Group__0 )
            {
             before(grammarAccess.getCreateEnvironmentAccess().getGroup()); 
            // InternalDomainmodel.g:219:3: ( rule__CreateEnvironment__Group__0 )
            // InternalDomainmodel.g:219:4: rule__CreateEnvironment__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCreateEnvironmentAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCreateEnvironment"


    // $ANTLR start "entryRuleAddToEnvironment"
    // InternalDomainmodel.g:228:1: entryRuleAddToEnvironment : ruleAddToEnvironment EOF ;
    public final void entryRuleAddToEnvironment() throws RecognitionException {
        try {
            // InternalDomainmodel.g:229:1: ( ruleAddToEnvironment EOF )
            // InternalDomainmodel.g:230:1: ruleAddToEnvironment EOF
            {
             before(grammarAccess.getAddToEnvironmentRule()); 
            pushFollow(FOLLOW_1);
            ruleAddToEnvironment();

            state._fsp--;

             after(grammarAccess.getAddToEnvironmentRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAddToEnvironment"


    // $ANTLR start "ruleAddToEnvironment"
    // InternalDomainmodel.g:237:1: ruleAddToEnvironment : ( ( rule__AddToEnvironment__Group__0 ) ) ;
    public final void ruleAddToEnvironment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:241:2: ( ( ( rule__AddToEnvironment__Group__0 ) ) )
            // InternalDomainmodel.g:242:2: ( ( rule__AddToEnvironment__Group__0 ) )
            {
            // InternalDomainmodel.g:242:2: ( ( rule__AddToEnvironment__Group__0 ) )
            // InternalDomainmodel.g:243:3: ( rule__AddToEnvironment__Group__0 )
            {
             before(grammarAccess.getAddToEnvironmentAccess().getGroup()); 
            // InternalDomainmodel.g:244:3: ( rule__AddToEnvironment__Group__0 )
            // InternalDomainmodel.g:244:4: rule__AddToEnvironment__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__AddToEnvironment__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAddToEnvironmentAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAddToEnvironment"


    // $ANTLR start "entryRuleRemoveFromEnvironment"
    // InternalDomainmodel.g:253:1: entryRuleRemoveFromEnvironment : ruleRemoveFromEnvironment EOF ;
    public final void entryRuleRemoveFromEnvironment() throws RecognitionException {
        try {
            // InternalDomainmodel.g:254:1: ( ruleRemoveFromEnvironment EOF )
            // InternalDomainmodel.g:255:1: ruleRemoveFromEnvironment EOF
            {
             before(grammarAccess.getRemoveFromEnvironmentRule()); 
            pushFollow(FOLLOW_1);
            ruleRemoveFromEnvironment();

            state._fsp--;

             after(grammarAccess.getRemoveFromEnvironmentRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRemoveFromEnvironment"


    // $ANTLR start "ruleRemoveFromEnvironment"
    // InternalDomainmodel.g:262:1: ruleRemoveFromEnvironment : ( ( rule__RemoveFromEnvironment__Group__0 ) ) ;
    public final void ruleRemoveFromEnvironment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:266:2: ( ( ( rule__RemoveFromEnvironment__Group__0 ) ) )
            // InternalDomainmodel.g:267:2: ( ( rule__RemoveFromEnvironment__Group__0 ) )
            {
            // InternalDomainmodel.g:267:2: ( ( rule__RemoveFromEnvironment__Group__0 ) )
            // InternalDomainmodel.g:268:3: ( rule__RemoveFromEnvironment__Group__0 )
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getGroup()); 
            // InternalDomainmodel.g:269:3: ( rule__RemoveFromEnvironment__Group__0 )
            // InternalDomainmodel.g:269:4: rule__RemoveFromEnvironment__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__RemoveFromEnvironment__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getRemoveFromEnvironmentAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRemoveFromEnvironment"


    // $ANTLR start "entryRuleSetDroneStart"
    // InternalDomainmodel.g:278:1: entryRuleSetDroneStart : ruleSetDroneStart EOF ;
    public final void entryRuleSetDroneStart() throws RecognitionException {
        try {
            // InternalDomainmodel.g:279:1: ( ruleSetDroneStart EOF )
            // InternalDomainmodel.g:280:1: ruleSetDroneStart EOF
            {
             before(grammarAccess.getSetDroneStartRule()); 
            pushFollow(FOLLOW_1);
            ruleSetDroneStart();

            state._fsp--;

             after(grammarAccess.getSetDroneStartRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSetDroneStart"


    // $ANTLR start "ruleSetDroneStart"
    // InternalDomainmodel.g:287:1: ruleSetDroneStart : ( ( rule__SetDroneStart__Group__0 ) ) ;
    public final void ruleSetDroneStart() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:291:2: ( ( ( rule__SetDroneStart__Group__0 ) ) )
            // InternalDomainmodel.g:292:2: ( ( rule__SetDroneStart__Group__0 ) )
            {
            // InternalDomainmodel.g:292:2: ( ( rule__SetDroneStart__Group__0 ) )
            // InternalDomainmodel.g:293:3: ( rule__SetDroneStart__Group__0 )
            {
             before(grammarAccess.getSetDroneStartAccess().getGroup()); 
            // InternalDomainmodel.g:294:3: ( rule__SetDroneStart__Group__0 )
            // InternalDomainmodel.g:294:4: rule__SetDroneStart__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneStartAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSetDroneStart"


    // $ANTLR start "entryRuleSetDroneEnd"
    // InternalDomainmodel.g:303:1: entryRuleSetDroneEnd : ruleSetDroneEnd EOF ;
    public final void entryRuleSetDroneEnd() throws RecognitionException {
        try {
            // InternalDomainmodel.g:304:1: ( ruleSetDroneEnd EOF )
            // InternalDomainmodel.g:305:1: ruleSetDroneEnd EOF
            {
             before(grammarAccess.getSetDroneEndRule()); 
            pushFollow(FOLLOW_1);
            ruleSetDroneEnd();

            state._fsp--;

             after(grammarAccess.getSetDroneEndRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSetDroneEnd"


    // $ANTLR start "ruleSetDroneEnd"
    // InternalDomainmodel.g:312:1: ruleSetDroneEnd : ( ( rule__SetDroneEnd__Group__0 ) ) ;
    public final void ruleSetDroneEnd() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:316:2: ( ( ( rule__SetDroneEnd__Group__0 ) ) )
            // InternalDomainmodel.g:317:2: ( ( rule__SetDroneEnd__Group__0 ) )
            {
            // InternalDomainmodel.g:317:2: ( ( rule__SetDroneEnd__Group__0 ) )
            // InternalDomainmodel.g:318:3: ( rule__SetDroneEnd__Group__0 )
            {
             before(grammarAccess.getSetDroneEndAccess().getGroup()); 
            // InternalDomainmodel.g:319:3: ( rule__SetDroneEnd__Group__0 )
            // InternalDomainmodel.g:319:4: rule__SetDroneEnd__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneEndAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSetDroneEnd"


    // $ANTLR start "rule__Element__Alternatives"
    // InternalDomainmodel.g:327:1: rule__Element__Alternatives : ( ( ruleCreateMap ) | ( ruleCreateDrone ) | ( ruleCreateObstacles ) | ( ruleCreateEnvironment ) | ( ruleAddToEnvironment ) | ( ruleRemoveFromEnvironment ) | ( ruleSetDroneStart ) | ( ruleSetDroneEnd ) );
    public final void rule__Element__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:331:1: ( ( ruleCreateMap ) | ( ruleCreateDrone ) | ( ruleCreateObstacles ) | ( ruleCreateEnvironment ) | ( ruleAddToEnvironment ) | ( ruleRemoveFromEnvironment ) | ( ruleSetDroneStart ) | ( ruleSetDroneEnd ) )
            int alt2=8;
            alt2 = dfa2.predict(input);
            switch (alt2) {
                case 1 :
                    // InternalDomainmodel.g:332:2: ( ruleCreateMap )
                    {
                    // InternalDomainmodel.g:332:2: ( ruleCreateMap )
                    // InternalDomainmodel.g:333:3: ruleCreateMap
                    {
                     before(grammarAccess.getElementAccess().getCreateMapParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleCreateMap();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getCreateMapParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:338:2: ( ruleCreateDrone )
                    {
                    // InternalDomainmodel.g:338:2: ( ruleCreateDrone )
                    // InternalDomainmodel.g:339:3: ruleCreateDrone
                    {
                     before(grammarAccess.getElementAccess().getCreateDroneParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleCreateDrone();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getCreateDroneParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalDomainmodel.g:344:2: ( ruleCreateObstacles )
                    {
                    // InternalDomainmodel.g:344:2: ( ruleCreateObstacles )
                    // InternalDomainmodel.g:345:3: ruleCreateObstacles
                    {
                     before(grammarAccess.getElementAccess().getCreateObstaclesParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleCreateObstacles();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getCreateObstaclesParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalDomainmodel.g:350:2: ( ruleCreateEnvironment )
                    {
                    // InternalDomainmodel.g:350:2: ( ruleCreateEnvironment )
                    // InternalDomainmodel.g:351:3: ruleCreateEnvironment
                    {
                     before(grammarAccess.getElementAccess().getCreateEnvironmentParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleCreateEnvironment();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getCreateEnvironmentParserRuleCall_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalDomainmodel.g:356:2: ( ruleAddToEnvironment )
                    {
                    // InternalDomainmodel.g:356:2: ( ruleAddToEnvironment )
                    // InternalDomainmodel.g:357:3: ruleAddToEnvironment
                    {
                     before(grammarAccess.getElementAccess().getAddToEnvironmentParserRuleCall_4()); 
                    pushFollow(FOLLOW_2);
                    ruleAddToEnvironment();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getAddToEnvironmentParserRuleCall_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalDomainmodel.g:362:2: ( ruleRemoveFromEnvironment )
                    {
                    // InternalDomainmodel.g:362:2: ( ruleRemoveFromEnvironment )
                    // InternalDomainmodel.g:363:3: ruleRemoveFromEnvironment
                    {
                     before(grammarAccess.getElementAccess().getRemoveFromEnvironmentParserRuleCall_5()); 
                    pushFollow(FOLLOW_2);
                    ruleRemoveFromEnvironment();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getRemoveFromEnvironmentParserRuleCall_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalDomainmodel.g:368:2: ( ruleSetDroneStart )
                    {
                    // InternalDomainmodel.g:368:2: ( ruleSetDroneStart )
                    // InternalDomainmodel.g:369:3: ruleSetDroneStart
                    {
                     before(grammarAccess.getElementAccess().getSetDroneStartParserRuleCall_6()); 
                    pushFollow(FOLLOW_2);
                    ruleSetDroneStart();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getSetDroneStartParserRuleCall_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalDomainmodel.g:374:2: ( ruleSetDroneEnd )
                    {
                    // InternalDomainmodel.g:374:2: ( ruleSetDroneEnd )
                    // InternalDomainmodel.g:375:3: ruleSetDroneEnd
                    {
                     before(grammarAccess.getElementAccess().getSetDroneEndParserRuleCall_7()); 
                    pushFollow(FOLLOW_2);
                    ruleSetDroneEnd();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getSetDroneEndParserRuleCall_7()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Element__Alternatives"


    // $ANTLR start "rule__CreateMap__Group__0"
    // InternalDomainmodel.g:384:1: rule__CreateMap__Group__0 : rule__CreateMap__Group__0__Impl rule__CreateMap__Group__1 ;
    public final void rule__CreateMap__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:388:1: ( rule__CreateMap__Group__0__Impl rule__CreateMap__Group__1 )
            // InternalDomainmodel.g:389:2: rule__CreateMap__Group__0__Impl rule__CreateMap__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__CreateMap__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__0"


    // $ANTLR start "rule__CreateMap__Group__0__Impl"
    // InternalDomainmodel.g:396:1: rule__CreateMap__Group__0__Impl : ( 'create map' ) ;
    public final void rule__CreateMap__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:400:1: ( ( 'create map' ) )
            // InternalDomainmodel.g:401:1: ( 'create map' )
            {
            // InternalDomainmodel.g:401:1: ( 'create map' )
            // InternalDomainmodel.g:402:2: 'create map'
            {
             before(grammarAccess.getCreateMapAccess().getCreateMapKeyword_0()); 
            match(input,11,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getCreateMapKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__0__Impl"


    // $ANTLR start "rule__CreateMap__Group__1"
    // InternalDomainmodel.g:411:1: rule__CreateMap__Group__1 : rule__CreateMap__Group__1__Impl rule__CreateMap__Group__2 ;
    public final void rule__CreateMap__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:415:1: ( rule__CreateMap__Group__1__Impl rule__CreateMap__Group__2 )
            // InternalDomainmodel.g:416:2: rule__CreateMap__Group__1__Impl rule__CreateMap__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__CreateMap__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__1"


    // $ANTLR start "rule__CreateMap__Group__1__Impl"
    // InternalDomainmodel.g:423:1: rule__CreateMap__Group__1__Impl : ( ( rule__CreateMap__NameAssignment_1 ) ) ;
    public final void rule__CreateMap__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:427:1: ( ( ( rule__CreateMap__NameAssignment_1 ) ) )
            // InternalDomainmodel.g:428:1: ( ( rule__CreateMap__NameAssignment_1 ) )
            {
            // InternalDomainmodel.g:428:1: ( ( rule__CreateMap__NameAssignment_1 ) )
            // InternalDomainmodel.g:429:2: ( rule__CreateMap__NameAssignment_1 )
            {
             before(grammarAccess.getCreateMapAccess().getNameAssignment_1()); 
            // InternalDomainmodel.g:430:2: ( rule__CreateMap__NameAssignment_1 )
            // InternalDomainmodel.g:430:3: rule__CreateMap__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateMap__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateMapAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__1__Impl"


    // $ANTLR start "rule__CreateMap__Group__2"
    // InternalDomainmodel.g:438:1: rule__CreateMap__Group__2 : rule__CreateMap__Group__2__Impl rule__CreateMap__Group__3 ;
    public final void rule__CreateMap__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:442:1: ( rule__CreateMap__Group__2__Impl rule__CreateMap__Group__3 )
            // InternalDomainmodel.g:443:2: rule__CreateMap__Group__2__Impl rule__CreateMap__Group__3
            {
            pushFollow(FOLLOW_6);
            rule__CreateMap__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__2"


    // $ANTLR start "rule__CreateMap__Group__2__Impl"
    // InternalDomainmodel.g:450:1: rule__CreateMap__Group__2__Impl : ( '(' ) ;
    public final void rule__CreateMap__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:454:1: ( ( '(' ) )
            // InternalDomainmodel.g:455:1: ( '(' )
            {
            // InternalDomainmodel.g:455:1: ( '(' )
            // InternalDomainmodel.g:456:2: '('
            {
             before(grammarAccess.getCreateMapAccess().getLeftParenthesisKeyword_2()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getLeftParenthesisKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__2__Impl"


    // $ANTLR start "rule__CreateMap__Group__3"
    // InternalDomainmodel.g:465:1: rule__CreateMap__Group__3 : rule__CreateMap__Group__3__Impl rule__CreateMap__Group__4 ;
    public final void rule__CreateMap__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:469:1: ( rule__CreateMap__Group__3__Impl rule__CreateMap__Group__4 )
            // InternalDomainmodel.g:470:2: rule__CreateMap__Group__3__Impl rule__CreateMap__Group__4
            {
            pushFollow(FOLLOW_7);
            rule__CreateMap__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__3"


    // $ANTLR start "rule__CreateMap__Group__3__Impl"
    // InternalDomainmodel.g:477:1: rule__CreateMap__Group__3__Impl : ( 'x =' ) ;
    public final void rule__CreateMap__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:481:1: ( ( 'x =' ) )
            // InternalDomainmodel.g:482:1: ( 'x =' )
            {
            // InternalDomainmodel.g:482:1: ( 'x =' )
            // InternalDomainmodel.g:483:2: 'x ='
            {
             before(grammarAccess.getCreateMapAccess().getXKeyword_3()); 
            match(input,13,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getXKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__3__Impl"


    // $ANTLR start "rule__CreateMap__Group__4"
    // InternalDomainmodel.g:492:1: rule__CreateMap__Group__4 : rule__CreateMap__Group__4__Impl rule__CreateMap__Group__5 ;
    public final void rule__CreateMap__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:496:1: ( rule__CreateMap__Group__4__Impl rule__CreateMap__Group__5 )
            // InternalDomainmodel.g:497:2: rule__CreateMap__Group__4__Impl rule__CreateMap__Group__5
            {
            pushFollow(FOLLOW_8);
            rule__CreateMap__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__4"


    // $ANTLR start "rule__CreateMap__Group__4__Impl"
    // InternalDomainmodel.g:504:1: rule__CreateMap__Group__4__Impl : ( ( rule__CreateMap__XAssignment_4 ) ) ;
    public final void rule__CreateMap__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:508:1: ( ( ( rule__CreateMap__XAssignment_4 ) ) )
            // InternalDomainmodel.g:509:1: ( ( rule__CreateMap__XAssignment_4 ) )
            {
            // InternalDomainmodel.g:509:1: ( ( rule__CreateMap__XAssignment_4 ) )
            // InternalDomainmodel.g:510:2: ( rule__CreateMap__XAssignment_4 )
            {
             before(grammarAccess.getCreateMapAccess().getXAssignment_4()); 
            // InternalDomainmodel.g:511:2: ( rule__CreateMap__XAssignment_4 )
            // InternalDomainmodel.g:511:3: rule__CreateMap__XAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__CreateMap__XAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getCreateMapAccess().getXAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__4__Impl"


    // $ANTLR start "rule__CreateMap__Group__5"
    // InternalDomainmodel.g:519:1: rule__CreateMap__Group__5 : rule__CreateMap__Group__5__Impl rule__CreateMap__Group__6 ;
    public final void rule__CreateMap__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:523:1: ( rule__CreateMap__Group__5__Impl rule__CreateMap__Group__6 )
            // InternalDomainmodel.g:524:2: rule__CreateMap__Group__5__Impl rule__CreateMap__Group__6
            {
            pushFollow(FOLLOW_7);
            rule__CreateMap__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__5"


    // $ANTLR start "rule__CreateMap__Group__5__Impl"
    // InternalDomainmodel.g:531:1: rule__CreateMap__Group__5__Impl : ( 'y =' ) ;
    public final void rule__CreateMap__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:535:1: ( ( 'y =' ) )
            // InternalDomainmodel.g:536:1: ( 'y =' )
            {
            // InternalDomainmodel.g:536:1: ( 'y =' )
            // InternalDomainmodel.g:537:2: 'y ='
            {
             before(grammarAccess.getCreateMapAccess().getYKeyword_5()); 
            match(input,14,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getYKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__5__Impl"


    // $ANTLR start "rule__CreateMap__Group__6"
    // InternalDomainmodel.g:546:1: rule__CreateMap__Group__6 : rule__CreateMap__Group__6__Impl rule__CreateMap__Group__7 ;
    public final void rule__CreateMap__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:550:1: ( rule__CreateMap__Group__6__Impl rule__CreateMap__Group__7 )
            // InternalDomainmodel.g:551:2: rule__CreateMap__Group__6__Impl rule__CreateMap__Group__7
            {
            pushFollow(FOLLOW_9);
            rule__CreateMap__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__6"


    // $ANTLR start "rule__CreateMap__Group__6__Impl"
    // InternalDomainmodel.g:558:1: rule__CreateMap__Group__6__Impl : ( ( rule__CreateMap__YAssignment_6 ) ) ;
    public final void rule__CreateMap__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:562:1: ( ( ( rule__CreateMap__YAssignment_6 ) ) )
            // InternalDomainmodel.g:563:1: ( ( rule__CreateMap__YAssignment_6 ) )
            {
            // InternalDomainmodel.g:563:1: ( ( rule__CreateMap__YAssignment_6 ) )
            // InternalDomainmodel.g:564:2: ( rule__CreateMap__YAssignment_6 )
            {
             before(grammarAccess.getCreateMapAccess().getYAssignment_6()); 
            // InternalDomainmodel.g:565:2: ( rule__CreateMap__YAssignment_6 )
            // InternalDomainmodel.g:565:3: rule__CreateMap__YAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__CreateMap__YAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getCreateMapAccess().getYAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__6__Impl"


    // $ANTLR start "rule__CreateMap__Group__7"
    // InternalDomainmodel.g:573:1: rule__CreateMap__Group__7 : rule__CreateMap__Group__7__Impl rule__CreateMap__Group__8 ;
    public final void rule__CreateMap__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:577:1: ( rule__CreateMap__Group__7__Impl rule__CreateMap__Group__8 )
            // InternalDomainmodel.g:578:2: rule__CreateMap__Group__7__Impl rule__CreateMap__Group__8
            {
            pushFollow(FOLLOW_7);
            rule__CreateMap__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__7"


    // $ANTLR start "rule__CreateMap__Group__7__Impl"
    // InternalDomainmodel.g:585:1: rule__CreateMap__Group__7__Impl : ( 'z =' ) ;
    public final void rule__CreateMap__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:589:1: ( ( 'z =' ) )
            // InternalDomainmodel.g:590:1: ( 'z =' )
            {
            // InternalDomainmodel.g:590:1: ( 'z =' )
            // InternalDomainmodel.g:591:2: 'z ='
            {
             before(grammarAccess.getCreateMapAccess().getZKeyword_7()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getZKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__7__Impl"


    // $ANTLR start "rule__CreateMap__Group__8"
    // InternalDomainmodel.g:600:1: rule__CreateMap__Group__8 : rule__CreateMap__Group__8__Impl rule__CreateMap__Group__9 ;
    public final void rule__CreateMap__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:604:1: ( rule__CreateMap__Group__8__Impl rule__CreateMap__Group__9 )
            // InternalDomainmodel.g:605:2: rule__CreateMap__Group__8__Impl rule__CreateMap__Group__9
            {
            pushFollow(FOLLOW_10);
            rule__CreateMap__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__8"


    // $ANTLR start "rule__CreateMap__Group__8__Impl"
    // InternalDomainmodel.g:612:1: rule__CreateMap__Group__8__Impl : ( ( rule__CreateMap__ZAssignment_8 ) ) ;
    public final void rule__CreateMap__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:616:1: ( ( ( rule__CreateMap__ZAssignment_8 ) ) )
            // InternalDomainmodel.g:617:1: ( ( rule__CreateMap__ZAssignment_8 ) )
            {
            // InternalDomainmodel.g:617:1: ( ( rule__CreateMap__ZAssignment_8 ) )
            // InternalDomainmodel.g:618:2: ( rule__CreateMap__ZAssignment_8 )
            {
             before(grammarAccess.getCreateMapAccess().getZAssignment_8()); 
            // InternalDomainmodel.g:619:2: ( rule__CreateMap__ZAssignment_8 )
            // InternalDomainmodel.g:619:3: rule__CreateMap__ZAssignment_8
            {
            pushFollow(FOLLOW_2);
            rule__CreateMap__ZAssignment_8();

            state._fsp--;


            }

             after(grammarAccess.getCreateMapAccess().getZAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__8__Impl"


    // $ANTLR start "rule__CreateMap__Group__9"
    // InternalDomainmodel.g:627:1: rule__CreateMap__Group__9 : rule__CreateMap__Group__9__Impl ;
    public final void rule__CreateMap__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:631:1: ( rule__CreateMap__Group__9__Impl )
            // InternalDomainmodel.g:632:2: rule__CreateMap__Group__9__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__9__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__9"


    // $ANTLR start "rule__CreateMap__Group__9__Impl"
    // InternalDomainmodel.g:638:1: rule__CreateMap__Group__9__Impl : ( ')' ) ;
    public final void rule__CreateMap__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:642:1: ( ( ')' ) )
            // InternalDomainmodel.g:643:1: ( ')' )
            {
            // InternalDomainmodel.g:643:1: ( ')' )
            // InternalDomainmodel.g:644:2: ')'
            {
             before(grammarAccess.getCreateMapAccess().getRightParenthesisKeyword_9()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getRightParenthesisKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__Group__9__Impl"


    // $ANTLR start "rule__CreateDrone__Group__0"
    // InternalDomainmodel.g:654:1: rule__CreateDrone__Group__0 : rule__CreateDrone__Group__0__Impl rule__CreateDrone__Group__1 ;
    public final void rule__CreateDrone__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:658:1: ( rule__CreateDrone__Group__0__Impl rule__CreateDrone__Group__1 )
            // InternalDomainmodel.g:659:2: rule__CreateDrone__Group__0__Impl rule__CreateDrone__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__CreateDrone__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__0"


    // $ANTLR start "rule__CreateDrone__Group__0__Impl"
    // InternalDomainmodel.g:666:1: rule__CreateDrone__Group__0__Impl : ( 'create drone' ) ;
    public final void rule__CreateDrone__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:670:1: ( ( 'create drone' ) )
            // InternalDomainmodel.g:671:1: ( 'create drone' )
            {
            // InternalDomainmodel.g:671:1: ( 'create drone' )
            // InternalDomainmodel.g:672:2: 'create drone'
            {
             before(grammarAccess.getCreateDroneAccess().getCreateDroneKeyword_0()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getCreateDroneKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__0__Impl"


    // $ANTLR start "rule__CreateDrone__Group__1"
    // InternalDomainmodel.g:681:1: rule__CreateDrone__Group__1 : rule__CreateDrone__Group__1__Impl rule__CreateDrone__Group__2 ;
    public final void rule__CreateDrone__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:685:1: ( rule__CreateDrone__Group__1__Impl rule__CreateDrone__Group__2 )
            // InternalDomainmodel.g:686:2: rule__CreateDrone__Group__1__Impl rule__CreateDrone__Group__2
            {
            pushFollow(FOLLOW_11);
            rule__CreateDrone__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__1"


    // $ANTLR start "rule__CreateDrone__Group__1__Impl"
    // InternalDomainmodel.g:693:1: rule__CreateDrone__Group__1__Impl : ( ( rule__CreateDrone__NameAssignment_1 ) ) ;
    public final void rule__CreateDrone__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:697:1: ( ( ( rule__CreateDrone__NameAssignment_1 ) ) )
            // InternalDomainmodel.g:698:1: ( ( rule__CreateDrone__NameAssignment_1 ) )
            {
            // InternalDomainmodel.g:698:1: ( ( rule__CreateDrone__NameAssignment_1 ) )
            // InternalDomainmodel.g:699:2: ( rule__CreateDrone__NameAssignment_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getNameAssignment_1()); 
            // InternalDomainmodel.g:700:2: ( rule__CreateDrone__NameAssignment_1 )
            // InternalDomainmodel.g:700:3: rule__CreateDrone__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__1__Impl"


    // $ANTLR start "rule__CreateDrone__Group__2"
    // InternalDomainmodel.g:708:1: rule__CreateDrone__Group__2 : rule__CreateDrone__Group__2__Impl rule__CreateDrone__Group__3 ;
    public final void rule__CreateDrone__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:712:1: ( rule__CreateDrone__Group__2__Impl rule__CreateDrone__Group__3 )
            // InternalDomainmodel.g:713:2: rule__CreateDrone__Group__2__Impl rule__CreateDrone__Group__3
            {
            pushFollow(FOLLOW_12);
            rule__CreateDrone__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__2"


    // $ANTLR start "rule__CreateDrone__Group__2__Impl"
    // InternalDomainmodel.g:720:1: rule__CreateDrone__Group__2__Impl : ( '{' ) ;
    public final void rule__CreateDrone__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:724:1: ( ( '{' ) )
            // InternalDomainmodel.g:725:1: ( '{' )
            {
            // InternalDomainmodel.g:725:1: ( '{' )
            // InternalDomainmodel.g:726:2: '{'
            {
             before(grammarAccess.getCreateDroneAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__2__Impl"


    // $ANTLR start "rule__CreateDrone__Group__3"
    // InternalDomainmodel.g:735:1: rule__CreateDrone__Group__3 : rule__CreateDrone__Group__3__Impl rule__CreateDrone__Group__4 ;
    public final void rule__CreateDrone__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:739:1: ( rule__CreateDrone__Group__3__Impl rule__CreateDrone__Group__4 )
            // InternalDomainmodel.g:740:2: rule__CreateDrone__Group__3__Impl rule__CreateDrone__Group__4
            {
            pushFollow(FOLLOW_7);
            rule__CreateDrone__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__3"


    // $ANTLR start "rule__CreateDrone__Group__3__Impl"
    // InternalDomainmodel.g:747:1: rule__CreateDrone__Group__3__Impl : ( 'speed =' ) ;
    public final void rule__CreateDrone__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:751:1: ( ( 'speed =' ) )
            // InternalDomainmodel.g:752:1: ( 'speed =' )
            {
            // InternalDomainmodel.g:752:1: ( 'speed =' )
            // InternalDomainmodel.g:753:2: 'speed ='
            {
             before(grammarAccess.getCreateDroneAccess().getSpeedKeyword_3()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getSpeedKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__3__Impl"


    // $ANTLR start "rule__CreateDrone__Group__4"
    // InternalDomainmodel.g:762:1: rule__CreateDrone__Group__4 : rule__CreateDrone__Group__4__Impl rule__CreateDrone__Group__5 ;
    public final void rule__CreateDrone__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:766:1: ( rule__CreateDrone__Group__4__Impl rule__CreateDrone__Group__5 )
            // InternalDomainmodel.g:767:2: rule__CreateDrone__Group__4__Impl rule__CreateDrone__Group__5
            {
            pushFollow(FOLLOW_13);
            rule__CreateDrone__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__4"


    // $ANTLR start "rule__CreateDrone__Group__4__Impl"
    // InternalDomainmodel.g:774:1: rule__CreateDrone__Group__4__Impl : ( ( rule__CreateDrone__SpeedAssignment_4 ) ) ;
    public final void rule__CreateDrone__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:778:1: ( ( ( rule__CreateDrone__SpeedAssignment_4 ) ) )
            // InternalDomainmodel.g:779:1: ( ( rule__CreateDrone__SpeedAssignment_4 ) )
            {
            // InternalDomainmodel.g:779:1: ( ( rule__CreateDrone__SpeedAssignment_4 ) )
            // InternalDomainmodel.g:780:2: ( rule__CreateDrone__SpeedAssignment_4 )
            {
             before(grammarAccess.getCreateDroneAccess().getSpeedAssignment_4()); 
            // InternalDomainmodel.g:781:2: ( rule__CreateDrone__SpeedAssignment_4 )
            // InternalDomainmodel.g:781:3: rule__CreateDrone__SpeedAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__SpeedAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getSpeedAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__4__Impl"


    // $ANTLR start "rule__CreateDrone__Group__5"
    // InternalDomainmodel.g:789:1: rule__CreateDrone__Group__5 : rule__CreateDrone__Group__5__Impl rule__CreateDrone__Group__6 ;
    public final void rule__CreateDrone__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:793:1: ( rule__CreateDrone__Group__5__Impl rule__CreateDrone__Group__6 )
            // InternalDomainmodel.g:794:2: rule__CreateDrone__Group__5__Impl rule__CreateDrone__Group__6
            {
            pushFollow(FOLLOW_7);
            rule__CreateDrone__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__5"


    // $ANTLR start "rule__CreateDrone__Group__5__Impl"
    // InternalDomainmodel.g:801:1: rule__CreateDrone__Group__5__Impl : ( 'weight =' ) ;
    public final void rule__CreateDrone__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:805:1: ( ( 'weight =' ) )
            // InternalDomainmodel.g:806:1: ( 'weight =' )
            {
            // InternalDomainmodel.g:806:1: ( 'weight =' )
            // InternalDomainmodel.g:807:2: 'weight ='
            {
             before(grammarAccess.getCreateDroneAccess().getWeightKeyword_5()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getWeightKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__5__Impl"


    // $ANTLR start "rule__CreateDrone__Group__6"
    // InternalDomainmodel.g:816:1: rule__CreateDrone__Group__6 : rule__CreateDrone__Group__6__Impl rule__CreateDrone__Group__7 ;
    public final void rule__CreateDrone__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:820:1: ( rule__CreateDrone__Group__6__Impl rule__CreateDrone__Group__7 )
            // InternalDomainmodel.g:821:2: rule__CreateDrone__Group__6__Impl rule__CreateDrone__Group__7
            {
            pushFollow(FOLLOW_14);
            rule__CreateDrone__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__6"


    // $ANTLR start "rule__CreateDrone__Group__6__Impl"
    // InternalDomainmodel.g:828:1: rule__CreateDrone__Group__6__Impl : ( ( rule__CreateDrone__WeightAssignment_6 ) ) ;
    public final void rule__CreateDrone__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:832:1: ( ( ( rule__CreateDrone__WeightAssignment_6 ) ) )
            // InternalDomainmodel.g:833:1: ( ( rule__CreateDrone__WeightAssignment_6 ) )
            {
            // InternalDomainmodel.g:833:1: ( ( rule__CreateDrone__WeightAssignment_6 ) )
            // InternalDomainmodel.g:834:2: ( rule__CreateDrone__WeightAssignment_6 )
            {
             before(grammarAccess.getCreateDroneAccess().getWeightAssignment_6()); 
            // InternalDomainmodel.g:835:2: ( rule__CreateDrone__WeightAssignment_6 )
            // InternalDomainmodel.g:835:3: rule__CreateDrone__WeightAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__WeightAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getWeightAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__6__Impl"


    // $ANTLR start "rule__CreateDrone__Group__7"
    // InternalDomainmodel.g:843:1: rule__CreateDrone__Group__7 : rule__CreateDrone__Group__7__Impl rule__CreateDrone__Group__8 ;
    public final void rule__CreateDrone__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:847:1: ( rule__CreateDrone__Group__7__Impl rule__CreateDrone__Group__8 )
            // InternalDomainmodel.g:848:2: rule__CreateDrone__Group__7__Impl rule__CreateDrone__Group__8
            {
            pushFollow(FOLLOW_7);
            rule__CreateDrone__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__7"


    // $ANTLR start "rule__CreateDrone__Group__7__Impl"
    // InternalDomainmodel.g:855:1: rule__CreateDrone__Group__7__Impl : ( 'lift =' ) ;
    public final void rule__CreateDrone__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:859:1: ( ( 'lift =' ) )
            // InternalDomainmodel.g:860:1: ( 'lift =' )
            {
            // InternalDomainmodel.g:860:1: ( 'lift =' )
            // InternalDomainmodel.g:861:2: 'lift ='
            {
             before(grammarAccess.getCreateDroneAccess().getLiftKeyword_7()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getLiftKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__7__Impl"


    // $ANTLR start "rule__CreateDrone__Group__8"
    // InternalDomainmodel.g:870:1: rule__CreateDrone__Group__8 : rule__CreateDrone__Group__8__Impl rule__CreateDrone__Group__9 ;
    public final void rule__CreateDrone__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:874:1: ( rule__CreateDrone__Group__8__Impl rule__CreateDrone__Group__9 )
            // InternalDomainmodel.g:875:2: rule__CreateDrone__Group__8__Impl rule__CreateDrone__Group__9
            {
            pushFollow(FOLLOW_15);
            rule__CreateDrone__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__8"


    // $ANTLR start "rule__CreateDrone__Group__8__Impl"
    // InternalDomainmodel.g:882:1: rule__CreateDrone__Group__8__Impl : ( ( rule__CreateDrone__LiftAssignment_8 ) ) ;
    public final void rule__CreateDrone__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:886:1: ( ( ( rule__CreateDrone__LiftAssignment_8 ) ) )
            // InternalDomainmodel.g:887:1: ( ( rule__CreateDrone__LiftAssignment_8 ) )
            {
            // InternalDomainmodel.g:887:1: ( ( rule__CreateDrone__LiftAssignment_8 ) )
            // InternalDomainmodel.g:888:2: ( rule__CreateDrone__LiftAssignment_8 )
            {
             before(grammarAccess.getCreateDroneAccess().getLiftAssignment_8()); 
            // InternalDomainmodel.g:889:2: ( rule__CreateDrone__LiftAssignment_8 )
            // InternalDomainmodel.g:889:3: rule__CreateDrone__LiftAssignment_8
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__LiftAssignment_8();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getLiftAssignment_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__8__Impl"


    // $ANTLR start "rule__CreateDrone__Group__9"
    // InternalDomainmodel.g:897:1: rule__CreateDrone__Group__9 : rule__CreateDrone__Group__9__Impl rule__CreateDrone__Group__10 ;
    public final void rule__CreateDrone__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:901:1: ( rule__CreateDrone__Group__9__Impl rule__CreateDrone__Group__10 )
            // InternalDomainmodel.g:902:2: rule__CreateDrone__Group__9__Impl rule__CreateDrone__Group__10
            {
            pushFollow(FOLLOW_7);
            rule__CreateDrone__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__9"


    // $ANTLR start "rule__CreateDrone__Group__9__Impl"
    // InternalDomainmodel.g:909:1: rule__CreateDrone__Group__9__Impl : ( 'energy =' ) ;
    public final void rule__CreateDrone__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:913:1: ( ( 'energy =' ) )
            // InternalDomainmodel.g:914:1: ( 'energy =' )
            {
            // InternalDomainmodel.g:914:1: ( 'energy =' )
            // InternalDomainmodel.g:915:2: 'energy ='
            {
             before(grammarAccess.getCreateDroneAccess().getEnergyKeyword_9()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getEnergyKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__9__Impl"


    // $ANTLR start "rule__CreateDrone__Group__10"
    // InternalDomainmodel.g:924:1: rule__CreateDrone__Group__10 : rule__CreateDrone__Group__10__Impl rule__CreateDrone__Group__11 ;
    public final void rule__CreateDrone__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:928:1: ( rule__CreateDrone__Group__10__Impl rule__CreateDrone__Group__11 )
            // InternalDomainmodel.g:929:2: rule__CreateDrone__Group__10__Impl rule__CreateDrone__Group__11
            {
            pushFollow(FOLLOW_16);
            rule__CreateDrone__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__10"


    // $ANTLR start "rule__CreateDrone__Group__10__Impl"
    // InternalDomainmodel.g:936:1: rule__CreateDrone__Group__10__Impl : ( ( rule__CreateDrone__EnergyAssignment_10 ) ) ;
    public final void rule__CreateDrone__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:940:1: ( ( ( rule__CreateDrone__EnergyAssignment_10 ) ) )
            // InternalDomainmodel.g:941:1: ( ( rule__CreateDrone__EnergyAssignment_10 ) )
            {
            // InternalDomainmodel.g:941:1: ( ( rule__CreateDrone__EnergyAssignment_10 ) )
            // InternalDomainmodel.g:942:2: ( rule__CreateDrone__EnergyAssignment_10 )
            {
             before(grammarAccess.getCreateDroneAccess().getEnergyAssignment_10()); 
            // InternalDomainmodel.g:943:2: ( rule__CreateDrone__EnergyAssignment_10 )
            // InternalDomainmodel.g:943:3: rule__CreateDrone__EnergyAssignment_10
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__EnergyAssignment_10();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getEnergyAssignment_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__10__Impl"


    // $ANTLR start "rule__CreateDrone__Group__11"
    // InternalDomainmodel.g:951:1: rule__CreateDrone__Group__11 : rule__CreateDrone__Group__11__Impl ;
    public final void rule__CreateDrone__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:955:1: ( rule__CreateDrone__Group__11__Impl )
            // InternalDomainmodel.g:956:2: rule__CreateDrone__Group__11__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__11__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__11"


    // $ANTLR start "rule__CreateDrone__Group__11__Impl"
    // InternalDomainmodel.g:962:1: rule__CreateDrone__Group__11__Impl : ( '}' ) ;
    public final void rule__CreateDrone__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:966:1: ( ( '}' ) )
            // InternalDomainmodel.g:967:1: ( '}' )
            {
            // InternalDomainmodel.g:967:1: ( '}' )
            // InternalDomainmodel.g:968:2: '}'
            {
             before(grammarAccess.getCreateDroneAccess().getRightCurlyBracketKeyword_11()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getRightCurlyBracketKeyword_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__Group__11__Impl"


    // $ANTLR start "rule__CreateObstacles__Group__0"
    // InternalDomainmodel.g:978:1: rule__CreateObstacles__Group__0 : rule__CreateObstacles__Group__0__Impl rule__CreateObstacles__Group__1 ;
    public final void rule__CreateObstacles__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:982:1: ( rule__CreateObstacles__Group__0__Impl rule__CreateObstacles__Group__1 )
            // InternalDomainmodel.g:983:2: rule__CreateObstacles__Group__0__Impl rule__CreateObstacles__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__CreateObstacles__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacles__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__0"


    // $ANTLR start "rule__CreateObstacles__Group__0__Impl"
    // InternalDomainmodel.g:990:1: rule__CreateObstacles__Group__0__Impl : ( 'create obstacles' ) ;
    public final void rule__CreateObstacles__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:994:1: ( ( 'create obstacles' ) )
            // InternalDomainmodel.g:995:1: ( 'create obstacles' )
            {
            // InternalDomainmodel.g:995:1: ( 'create obstacles' )
            // InternalDomainmodel.g:996:2: 'create obstacles'
            {
             before(grammarAccess.getCreateObstaclesAccess().getCreateObstaclesKeyword_0()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getCreateObstaclesAccess().getCreateObstaclesKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__0__Impl"


    // $ANTLR start "rule__CreateObstacles__Group__1"
    // InternalDomainmodel.g:1005:1: rule__CreateObstacles__Group__1 : rule__CreateObstacles__Group__1__Impl rule__CreateObstacles__Group__2 ;
    public final void rule__CreateObstacles__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1009:1: ( rule__CreateObstacles__Group__1__Impl rule__CreateObstacles__Group__2 )
            // InternalDomainmodel.g:1010:2: rule__CreateObstacles__Group__1__Impl rule__CreateObstacles__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__CreateObstacles__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacles__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__1"


    // $ANTLR start "rule__CreateObstacles__Group__1__Impl"
    // InternalDomainmodel.g:1017:1: rule__CreateObstacles__Group__1__Impl : ( ( rule__CreateObstacles__NameAssignment_1 ) ) ;
    public final void rule__CreateObstacles__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1021:1: ( ( ( rule__CreateObstacles__NameAssignment_1 ) ) )
            // InternalDomainmodel.g:1022:1: ( ( rule__CreateObstacles__NameAssignment_1 ) )
            {
            // InternalDomainmodel.g:1022:1: ( ( rule__CreateObstacles__NameAssignment_1 ) )
            // InternalDomainmodel.g:1023:2: ( rule__CreateObstacles__NameAssignment_1 )
            {
             before(grammarAccess.getCreateObstaclesAccess().getNameAssignment_1()); 
            // InternalDomainmodel.g:1024:2: ( rule__CreateObstacles__NameAssignment_1 )
            // InternalDomainmodel.g:1024:3: rule__CreateObstacles__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacles__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateObstaclesAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__1__Impl"


    // $ANTLR start "rule__CreateObstacles__Group__2"
    // InternalDomainmodel.g:1032:1: rule__CreateObstacles__Group__2 : rule__CreateObstacles__Group__2__Impl rule__CreateObstacles__Group__3 ;
    public final void rule__CreateObstacles__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1036:1: ( rule__CreateObstacles__Group__2__Impl rule__CreateObstacles__Group__3 )
            // InternalDomainmodel.g:1037:2: rule__CreateObstacles__Group__2__Impl rule__CreateObstacles__Group__3
            {
            pushFollow(FOLLOW_17);
            rule__CreateObstacles__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacles__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__2"


    // $ANTLR start "rule__CreateObstacles__Group__2__Impl"
    // InternalDomainmodel.g:1044:1: rule__CreateObstacles__Group__2__Impl : ( '(' ) ;
    public final void rule__CreateObstacles__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1048:1: ( ( '(' ) )
            // InternalDomainmodel.g:1049:1: ( '(' )
            {
            // InternalDomainmodel.g:1049:1: ( '(' )
            // InternalDomainmodel.g:1050:2: '('
            {
             before(grammarAccess.getCreateObstaclesAccess().getLeftParenthesisKeyword_2()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getCreateObstaclesAccess().getLeftParenthesisKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__2__Impl"


    // $ANTLR start "rule__CreateObstacles__Group__3"
    // InternalDomainmodel.g:1059:1: rule__CreateObstacles__Group__3 : rule__CreateObstacles__Group__3__Impl rule__CreateObstacles__Group__4 ;
    public final void rule__CreateObstacles__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1063:1: ( rule__CreateObstacles__Group__3__Impl rule__CreateObstacles__Group__4 )
            // InternalDomainmodel.g:1064:2: rule__CreateObstacles__Group__3__Impl rule__CreateObstacles__Group__4
            {
            pushFollow(FOLLOW_10);
            rule__CreateObstacles__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacles__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__3"


    // $ANTLR start "rule__CreateObstacles__Group__3__Impl"
    // InternalDomainmodel.g:1071:1: rule__CreateObstacles__Group__3__Impl : ( ( ( rule__CreateObstacles__CoordinatesAssignment_3 ) ) ( ( rule__CreateObstacles__CoordinatesAssignment_3 )* ) ) ;
    public final void rule__CreateObstacles__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1075:1: ( ( ( ( rule__CreateObstacles__CoordinatesAssignment_3 ) ) ( ( rule__CreateObstacles__CoordinatesAssignment_3 )* ) ) )
            // InternalDomainmodel.g:1076:1: ( ( ( rule__CreateObstacles__CoordinatesAssignment_3 ) ) ( ( rule__CreateObstacles__CoordinatesAssignment_3 )* ) )
            {
            // InternalDomainmodel.g:1076:1: ( ( ( rule__CreateObstacles__CoordinatesAssignment_3 ) ) ( ( rule__CreateObstacles__CoordinatesAssignment_3 )* ) )
            // InternalDomainmodel.g:1077:2: ( ( rule__CreateObstacles__CoordinatesAssignment_3 ) ) ( ( rule__CreateObstacles__CoordinatesAssignment_3 )* )
            {
            // InternalDomainmodel.g:1077:2: ( ( rule__CreateObstacles__CoordinatesAssignment_3 ) )
            // InternalDomainmodel.g:1078:3: ( rule__CreateObstacles__CoordinatesAssignment_3 )
            {
             before(grammarAccess.getCreateObstaclesAccess().getCoordinatesAssignment_3()); 
            // InternalDomainmodel.g:1079:3: ( rule__CreateObstacles__CoordinatesAssignment_3 )
            // InternalDomainmodel.g:1079:4: rule__CreateObstacles__CoordinatesAssignment_3
            {
            pushFollow(FOLLOW_18);
            rule__CreateObstacles__CoordinatesAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getCreateObstaclesAccess().getCoordinatesAssignment_3()); 

            }

            // InternalDomainmodel.g:1082:2: ( ( rule__CreateObstacles__CoordinatesAssignment_3 )* )
            // InternalDomainmodel.g:1083:3: ( rule__CreateObstacles__CoordinatesAssignment_3 )*
            {
             before(grammarAccess.getCreateObstaclesAccess().getCoordinatesAssignment_3()); 
            // InternalDomainmodel.g:1084:3: ( rule__CreateObstacles__CoordinatesAssignment_3 )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==25) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalDomainmodel.g:1084:4: rule__CreateObstacles__CoordinatesAssignment_3
            	    {
            	    pushFollow(FOLLOW_18);
            	    rule__CreateObstacles__CoordinatesAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

             after(grammarAccess.getCreateObstaclesAccess().getCoordinatesAssignment_3()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__3__Impl"


    // $ANTLR start "rule__CreateObstacles__Group__4"
    // InternalDomainmodel.g:1093:1: rule__CreateObstacles__Group__4 : rule__CreateObstacles__Group__4__Impl ;
    public final void rule__CreateObstacles__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1097:1: ( rule__CreateObstacles__Group__4__Impl )
            // InternalDomainmodel.g:1098:2: rule__CreateObstacles__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacles__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__4"


    // $ANTLR start "rule__CreateObstacles__Group__4__Impl"
    // InternalDomainmodel.g:1104:1: rule__CreateObstacles__Group__4__Impl : ( ')' ) ;
    public final void rule__CreateObstacles__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1108:1: ( ( ')' ) )
            // InternalDomainmodel.g:1109:1: ( ')' )
            {
            // InternalDomainmodel.g:1109:1: ( ')' )
            // InternalDomainmodel.g:1110:2: ')'
            {
             before(grammarAccess.getCreateObstaclesAccess().getRightParenthesisKeyword_4()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCreateObstaclesAccess().getRightParenthesisKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__Group__4__Impl"


    // $ANTLR start "rule__Coordinates__Group__0"
    // InternalDomainmodel.g:1120:1: rule__Coordinates__Group__0 : rule__Coordinates__Group__0__Impl rule__Coordinates__Group__1 ;
    public final void rule__Coordinates__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1124:1: ( rule__Coordinates__Group__0__Impl rule__Coordinates__Group__1 )
            // InternalDomainmodel.g:1125:2: rule__Coordinates__Group__0__Impl rule__Coordinates__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__Coordinates__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__0"


    // $ANTLR start "rule__Coordinates__Group__0__Impl"
    // InternalDomainmodel.g:1132:1: rule__Coordinates__Group__0__Impl : ( '[' ) ;
    public final void rule__Coordinates__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1136:1: ( ( '[' ) )
            // InternalDomainmodel.g:1137:1: ( '[' )
            {
            // InternalDomainmodel.g:1137:1: ( '[' )
            // InternalDomainmodel.g:1138:2: '['
            {
             before(grammarAccess.getCoordinatesAccess().getLeftSquareBracketKeyword_0()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getCoordinatesAccess().getLeftSquareBracketKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__0__Impl"


    // $ANTLR start "rule__Coordinates__Group__1"
    // InternalDomainmodel.g:1147:1: rule__Coordinates__Group__1 : rule__Coordinates__Group__1__Impl rule__Coordinates__Group__2 ;
    public final void rule__Coordinates__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1151:1: ( rule__Coordinates__Group__1__Impl rule__Coordinates__Group__2 )
            // InternalDomainmodel.g:1152:2: rule__Coordinates__Group__1__Impl rule__Coordinates__Group__2
            {
            pushFollow(FOLLOW_19);
            rule__Coordinates__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__1"


    // $ANTLR start "rule__Coordinates__Group__1__Impl"
    // InternalDomainmodel.g:1159:1: rule__Coordinates__Group__1__Impl : ( ( rule__Coordinates__XAssignment_1 ) ) ;
    public final void rule__Coordinates__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1163:1: ( ( ( rule__Coordinates__XAssignment_1 ) ) )
            // InternalDomainmodel.g:1164:1: ( ( rule__Coordinates__XAssignment_1 ) )
            {
            // InternalDomainmodel.g:1164:1: ( ( rule__Coordinates__XAssignment_1 ) )
            // InternalDomainmodel.g:1165:2: ( rule__Coordinates__XAssignment_1 )
            {
             before(grammarAccess.getCoordinatesAccess().getXAssignment_1()); 
            // InternalDomainmodel.g:1166:2: ( rule__Coordinates__XAssignment_1 )
            // InternalDomainmodel.g:1166:3: rule__Coordinates__XAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates__XAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCoordinatesAccess().getXAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__1__Impl"


    // $ANTLR start "rule__Coordinates__Group__2"
    // InternalDomainmodel.g:1174:1: rule__Coordinates__Group__2 : rule__Coordinates__Group__2__Impl rule__Coordinates__Group__3 ;
    public final void rule__Coordinates__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1178:1: ( rule__Coordinates__Group__2__Impl rule__Coordinates__Group__3 )
            // InternalDomainmodel.g:1179:2: rule__Coordinates__Group__2__Impl rule__Coordinates__Group__3
            {
            pushFollow(FOLLOW_7);
            rule__Coordinates__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__2"


    // $ANTLR start "rule__Coordinates__Group__2__Impl"
    // InternalDomainmodel.g:1186:1: rule__Coordinates__Group__2__Impl : ( ',' ) ;
    public final void rule__Coordinates__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1190:1: ( ( ',' ) )
            // InternalDomainmodel.g:1191:1: ( ',' )
            {
            // InternalDomainmodel.g:1191:1: ( ',' )
            // InternalDomainmodel.g:1192:2: ','
            {
             before(grammarAccess.getCoordinatesAccess().getCommaKeyword_2()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getCoordinatesAccess().getCommaKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__2__Impl"


    // $ANTLR start "rule__Coordinates__Group__3"
    // InternalDomainmodel.g:1201:1: rule__Coordinates__Group__3 : rule__Coordinates__Group__3__Impl rule__Coordinates__Group__4 ;
    public final void rule__Coordinates__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1205:1: ( rule__Coordinates__Group__3__Impl rule__Coordinates__Group__4 )
            // InternalDomainmodel.g:1206:2: rule__Coordinates__Group__3__Impl rule__Coordinates__Group__4
            {
            pushFollow(FOLLOW_19);
            rule__Coordinates__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__3"


    // $ANTLR start "rule__Coordinates__Group__3__Impl"
    // InternalDomainmodel.g:1213:1: rule__Coordinates__Group__3__Impl : ( ( rule__Coordinates__YAssignment_3 ) ) ;
    public final void rule__Coordinates__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1217:1: ( ( ( rule__Coordinates__YAssignment_3 ) ) )
            // InternalDomainmodel.g:1218:1: ( ( rule__Coordinates__YAssignment_3 ) )
            {
            // InternalDomainmodel.g:1218:1: ( ( rule__Coordinates__YAssignment_3 ) )
            // InternalDomainmodel.g:1219:2: ( rule__Coordinates__YAssignment_3 )
            {
             before(grammarAccess.getCoordinatesAccess().getYAssignment_3()); 
            // InternalDomainmodel.g:1220:2: ( rule__Coordinates__YAssignment_3 )
            // InternalDomainmodel.g:1220:3: rule__Coordinates__YAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates__YAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getCoordinatesAccess().getYAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__3__Impl"


    // $ANTLR start "rule__Coordinates__Group__4"
    // InternalDomainmodel.g:1228:1: rule__Coordinates__Group__4 : rule__Coordinates__Group__4__Impl rule__Coordinates__Group__5 ;
    public final void rule__Coordinates__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1232:1: ( rule__Coordinates__Group__4__Impl rule__Coordinates__Group__5 )
            // InternalDomainmodel.g:1233:2: rule__Coordinates__Group__4__Impl rule__Coordinates__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__Coordinates__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__4"


    // $ANTLR start "rule__Coordinates__Group__4__Impl"
    // InternalDomainmodel.g:1240:1: rule__Coordinates__Group__4__Impl : ( ',' ) ;
    public final void rule__Coordinates__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1244:1: ( ( ',' ) )
            // InternalDomainmodel.g:1245:1: ( ',' )
            {
            // InternalDomainmodel.g:1245:1: ( ',' )
            // InternalDomainmodel.g:1246:2: ','
            {
             before(grammarAccess.getCoordinatesAccess().getCommaKeyword_4()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getCoordinatesAccess().getCommaKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__4__Impl"


    // $ANTLR start "rule__Coordinates__Group__5"
    // InternalDomainmodel.g:1255:1: rule__Coordinates__Group__5 : rule__Coordinates__Group__5__Impl rule__Coordinates__Group__6 ;
    public final void rule__Coordinates__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1259:1: ( rule__Coordinates__Group__5__Impl rule__Coordinates__Group__6 )
            // InternalDomainmodel.g:1260:2: rule__Coordinates__Group__5__Impl rule__Coordinates__Group__6
            {
            pushFollow(FOLLOW_20);
            rule__Coordinates__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__5"


    // $ANTLR start "rule__Coordinates__Group__5__Impl"
    // InternalDomainmodel.g:1267:1: rule__Coordinates__Group__5__Impl : ( ( rule__Coordinates__ZAssignment_5 ) ) ;
    public final void rule__Coordinates__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1271:1: ( ( ( rule__Coordinates__ZAssignment_5 ) ) )
            // InternalDomainmodel.g:1272:1: ( ( rule__Coordinates__ZAssignment_5 ) )
            {
            // InternalDomainmodel.g:1272:1: ( ( rule__Coordinates__ZAssignment_5 ) )
            // InternalDomainmodel.g:1273:2: ( rule__Coordinates__ZAssignment_5 )
            {
             before(grammarAccess.getCoordinatesAccess().getZAssignment_5()); 
            // InternalDomainmodel.g:1274:2: ( rule__Coordinates__ZAssignment_5 )
            // InternalDomainmodel.g:1274:3: rule__Coordinates__ZAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates__ZAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getCoordinatesAccess().getZAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__5__Impl"


    // $ANTLR start "rule__Coordinates__Group__6"
    // InternalDomainmodel.g:1282:1: rule__Coordinates__Group__6 : rule__Coordinates__Group__6__Impl ;
    public final void rule__Coordinates__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1286:1: ( rule__Coordinates__Group__6__Impl )
            // InternalDomainmodel.g:1287:2: rule__Coordinates__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__6"


    // $ANTLR start "rule__Coordinates__Group__6__Impl"
    // InternalDomainmodel.g:1293:1: rule__Coordinates__Group__6__Impl : ( ']' ) ;
    public final void rule__Coordinates__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1297:1: ( ( ']' ) )
            // InternalDomainmodel.g:1298:1: ( ']' )
            {
            // InternalDomainmodel.g:1298:1: ( ']' )
            // InternalDomainmodel.g:1299:2: ']'
            {
             before(grammarAccess.getCoordinatesAccess().getRightSquareBracketKeyword_6()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getCoordinatesAccess().getRightSquareBracketKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__Group__6__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__0"
    // InternalDomainmodel.g:1309:1: rule__CreateEnvironment__Group__0 : rule__CreateEnvironment__Group__0__Impl rule__CreateEnvironment__Group__1 ;
    public final void rule__CreateEnvironment__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1313:1: ( rule__CreateEnvironment__Group__0__Impl rule__CreateEnvironment__Group__1 )
            // InternalDomainmodel.g:1314:2: rule__CreateEnvironment__Group__0__Impl rule__CreateEnvironment__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__CreateEnvironment__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__0"


    // $ANTLR start "rule__CreateEnvironment__Group__0__Impl"
    // InternalDomainmodel.g:1321:1: rule__CreateEnvironment__Group__0__Impl : ( 'create environment' ) ;
    public final void rule__CreateEnvironment__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1325:1: ( ( 'create environment' ) )
            // InternalDomainmodel.g:1326:1: ( 'create environment' )
            {
            // InternalDomainmodel.g:1326:1: ( 'create environment' )
            // InternalDomainmodel.g:1327:2: 'create environment'
            {
             before(grammarAccess.getCreateEnvironmentAccess().getCreateEnvironmentKeyword_0()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getCreateEnvironmentKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__0__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__1"
    // InternalDomainmodel.g:1336:1: rule__CreateEnvironment__Group__1 : rule__CreateEnvironment__Group__1__Impl rule__CreateEnvironment__Group__2 ;
    public final void rule__CreateEnvironment__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1340:1: ( rule__CreateEnvironment__Group__1__Impl rule__CreateEnvironment__Group__2 )
            // InternalDomainmodel.g:1341:2: rule__CreateEnvironment__Group__1__Impl rule__CreateEnvironment__Group__2
            {
            pushFollow(FOLLOW_5);
            rule__CreateEnvironment__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__1"


    // $ANTLR start "rule__CreateEnvironment__Group__1__Impl"
    // InternalDomainmodel.g:1348:1: rule__CreateEnvironment__Group__1__Impl : ( ( rule__CreateEnvironment__NameAssignment_1 ) ) ;
    public final void rule__CreateEnvironment__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1352:1: ( ( ( rule__CreateEnvironment__NameAssignment_1 ) ) )
            // InternalDomainmodel.g:1353:1: ( ( rule__CreateEnvironment__NameAssignment_1 ) )
            {
            // InternalDomainmodel.g:1353:1: ( ( rule__CreateEnvironment__NameAssignment_1 ) )
            // InternalDomainmodel.g:1354:2: ( rule__CreateEnvironment__NameAssignment_1 )
            {
             before(grammarAccess.getCreateEnvironmentAccess().getNameAssignment_1()); 
            // InternalDomainmodel.g:1355:2: ( rule__CreateEnvironment__NameAssignment_1 )
            // InternalDomainmodel.g:1355:3: rule__CreateEnvironment__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateEnvironmentAccess().getNameAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__1__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__2"
    // InternalDomainmodel.g:1363:1: rule__CreateEnvironment__Group__2 : rule__CreateEnvironment__Group__2__Impl rule__CreateEnvironment__Group__3 ;
    public final void rule__CreateEnvironment__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1367:1: ( rule__CreateEnvironment__Group__2__Impl rule__CreateEnvironment__Group__3 )
            // InternalDomainmodel.g:1368:2: rule__CreateEnvironment__Group__2__Impl rule__CreateEnvironment__Group__3
            {
            pushFollow(FOLLOW_21);
            rule__CreateEnvironment__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__2"


    // $ANTLR start "rule__CreateEnvironment__Group__2__Impl"
    // InternalDomainmodel.g:1375:1: rule__CreateEnvironment__Group__2__Impl : ( '(' ) ;
    public final void rule__CreateEnvironment__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1379:1: ( ( '(' ) )
            // InternalDomainmodel.g:1380:1: ( '(' )
            {
            // InternalDomainmodel.g:1380:1: ( '(' )
            // InternalDomainmodel.g:1381:2: '('
            {
             before(grammarAccess.getCreateEnvironmentAccess().getLeftParenthesisKeyword_2()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getLeftParenthesisKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__2__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__3"
    // InternalDomainmodel.g:1390:1: rule__CreateEnvironment__Group__3 : rule__CreateEnvironment__Group__3__Impl rule__CreateEnvironment__Group__4 ;
    public final void rule__CreateEnvironment__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1394:1: ( rule__CreateEnvironment__Group__3__Impl rule__CreateEnvironment__Group__4 )
            // InternalDomainmodel.g:1395:2: rule__CreateEnvironment__Group__3__Impl rule__CreateEnvironment__Group__4
            {
            pushFollow(FOLLOW_4);
            rule__CreateEnvironment__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__3"


    // $ANTLR start "rule__CreateEnvironment__Group__3__Impl"
    // InternalDomainmodel.g:1402:1: rule__CreateEnvironment__Group__3__Impl : ( 'map =' ) ;
    public final void rule__CreateEnvironment__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1406:1: ( ( 'map =' ) )
            // InternalDomainmodel.g:1407:1: ( 'map =' )
            {
            // InternalDomainmodel.g:1407:1: ( 'map =' )
            // InternalDomainmodel.g:1408:2: 'map ='
            {
             before(grammarAccess.getCreateEnvironmentAccess().getMapKeyword_3()); 
            match(input,29,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getMapKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__3__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__4"
    // InternalDomainmodel.g:1417:1: rule__CreateEnvironment__Group__4 : rule__CreateEnvironment__Group__4__Impl rule__CreateEnvironment__Group__5 ;
    public final void rule__CreateEnvironment__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1421:1: ( rule__CreateEnvironment__Group__4__Impl rule__CreateEnvironment__Group__5 )
            // InternalDomainmodel.g:1422:2: rule__CreateEnvironment__Group__4__Impl rule__CreateEnvironment__Group__5
            {
            pushFollow(FOLLOW_22);
            rule__CreateEnvironment__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__4"


    // $ANTLR start "rule__CreateEnvironment__Group__4__Impl"
    // InternalDomainmodel.g:1429:1: rule__CreateEnvironment__Group__4__Impl : ( ( rule__CreateEnvironment__MapAssignment_4 ) ) ;
    public final void rule__CreateEnvironment__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1433:1: ( ( ( rule__CreateEnvironment__MapAssignment_4 ) ) )
            // InternalDomainmodel.g:1434:1: ( ( rule__CreateEnvironment__MapAssignment_4 ) )
            {
            // InternalDomainmodel.g:1434:1: ( ( rule__CreateEnvironment__MapAssignment_4 ) )
            // InternalDomainmodel.g:1435:2: ( rule__CreateEnvironment__MapAssignment_4 )
            {
             before(grammarAccess.getCreateEnvironmentAccess().getMapAssignment_4()); 
            // InternalDomainmodel.g:1436:2: ( rule__CreateEnvironment__MapAssignment_4 )
            // InternalDomainmodel.g:1436:3: rule__CreateEnvironment__MapAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__MapAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getCreateEnvironmentAccess().getMapAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__4__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__5"
    // InternalDomainmodel.g:1444:1: rule__CreateEnvironment__Group__5 : rule__CreateEnvironment__Group__5__Impl rule__CreateEnvironment__Group__6 ;
    public final void rule__CreateEnvironment__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1448:1: ( rule__CreateEnvironment__Group__5__Impl rule__CreateEnvironment__Group__6 )
            // InternalDomainmodel.g:1449:2: rule__CreateEnvironment__Group__5__Impl rule__CreateEnvironment__Group__6
            {
            pushFollow(FOLLOW_17);
            rule__CreateEnvironment__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__5"


    // $ANTLR start "rule__CreateEnvironment__Group__5__Impl"
    // InternalDomainmodel.g:1456:1: rule__CreateEnvironment__Group__5__Impl : ( 'obstacles =' ) ;
    public final void rule__CreateEnvironment__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1460:1: ( ( 'obstacles =' ) )
            // InternalDomainmodel.g:1461:1: ( 'obstacles =' )
            {
            // InternalDomainmodel.g:1461:1: ( 'obstacles =' )
            // InternalDomainmodel.g:1462:2: 'obstacles ='
            {
             before(grammarAccess.getCreateEnvironmentAccess().getObstaclesKeyword_5()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getObstaclesKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__5__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__6"
    // InternalDomainmodel.g:1471:1: rule__CreateEnvironment__Group__6 : rule__CreateEnvironment__Group__6__Impl rule__CreateEnvironment__Group__7 ;
    public final void rule__CreateEnvironment__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1475:1: ( rule__CreateEnvironment__Group__6__Impl rule__CreateEnvironment__Group__7 )
            // InternalDomainmodel.g:1476:2: rule__CreateEnvironment__Group__6__Impl rule__CreateEnvironment__Group__7
            {
            pushFollow(FOLLOW_4);
            rule__CreateEnvironment__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__6"


    // $ANTLR start "rule__CreateEnvironment__Group__6__Impl"
    // InternalDomainmodel.g:1483:1: rule__CreateEnvironment__Group__6__Impl : ( '[' ) ;
    public final void rule__CreateEnvironment__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1487:1: ( ( '[' ) )
            // InternalDomainmodel.g:1488:1: ( '[' )
            {
            // InternalDomainmodel.g:1488:1: ( '[' )
            // InternalDomainmodel.g:1489:2: '['
            {
             before(grammarAccess.getCreateEnvironmentAccess().getLeftSquareBracketKeyword_6()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getLeftSquareBracketKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__6__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__7"
    // InternalDomainmodel.g:1498:1: rule__CreateEnvironment__Group__7 : rule__CreateEnvironment__Group__7__Impl rule__CreateEnvironment__Group__8 ;
    public final void rule__CreateEnvironment__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1502:1: ( rule__CreateEnvironment__Group__7__Impl rule__CreateEnvironment__Group__8 )
            // InternalDomainmodel.g:1503:2: rule__CreateEnvironment__Group__7__Impl rule__CreateEnvironment__Group__8
            {
            pushFollow(FOLLOW_20);
            rule__CreateEnvironment__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__7"


    // $ANTLR start "rule__CreateEnvironment__Group__7__Impl"
    // InternalDomainmodel.g:1510:1: rule__CreateEnvironment__Group__7__Impl : ( ( rule__CreateEnvironment__ObstaclesAssignment_7 ) ) ;
    public final void rule__CreateEnvironment__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1514:1: ( ( ( rule__CreateEnvironment__ObstaclesAssignment_7 ) ) )
            // InternalDomainmodel.g:1515:1: ( ( rule__CreateEnvironment__ObstaclesAssignment_7 ) )
            {
            // InternalDomainmodel.g:1515:1: ( ( rule__CreateEnvironment__ObstaclesAssignment_7 ) )
            // InternalDomainmodel.g:1516:2: ( rule__CreateEnvironment__ObstaclesAssignment_7 )
            {
             before(grammarAccess.getCreateEnvironmentAccess().getObstaclesAssignment_7()); 
            // InternalDomainmodel.g:1517:2: ( rule__CreateEnvironment__ObstaclesAssignment_7 )
            // InternalDomainmodel.g:1517:3: rule__CreateEnvironment__ObstaclesAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__ObstaclesAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getCreateEnvironmentAccess().getObstaclesAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__7__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__8"
    // InternalDomainmodel.g:1525:1: rule__CreateEnvironment__Group__8 : rule__CreateEnvironment__Group__8__Impl rule__CreateEnvironment__Group__9 ;
    public final void rule__CreateEnvironment__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1529:1: ( rule__CreateEnvironment__Group__8__Impl rule__CreateEnvironment__Group__9 )
            // InternalDomainmodel.g:1530:2: rule__CreateEnvironment__Group__8__Impl rule__CreateEnvironment__Group__9
            {
            pushFollow(FOLLOW_23);
            rule__CreateEnvironment__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__8"


    // $ANTLR start "rule__CreateEnvironment__Group__8__Impl"
    // InternalDomainmodel.g:1537:1: rule__CreateEnvironment__Group__8__Impl : ( ']' ) ;
    public final void rule__CreateEnvironment__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1541:1: ( ( ']' ) )
            // InternalDomainmodel.g:1542:1: ( ']' )
            {
            // InternalDomainmodel.g:1542:1: ( ']' )
            // InternalDomainmodel.g:1543:2: ']'
            {
             before(grammarAccess.getCreateEnvironmentAccess().getRightSquareBracketKeyword_8()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getRightSquareBracketKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__8__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__9"
    // InternalDomainmodel.g:1552:1: rule__CreateEnvironment__Group__9 : rule__CreateEnvironment__Group__9__Impl rule__CreateEnvironment__Group__10 ;
    public final void rule__CreateEnvironment__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1556:1: ( rule__CreateEnvironment__Group__9__Impl rule__CreateEnvironment__Group__10 )
            // InternalDomainmodel.g:1557:2: rule__CreateEnvironment__Group__9__Impl rule__CreateEnvironment__Group__10
            {
            pushFollow(FOLLOW_17);
            rule__CreateEnvironment__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__9"


    // $ANTLR start "rule__CreateEnvironment__Group__9__Impl"
    // InternalDomainmodel.g:1564:1: rule__CreateEnvironment__Group__9__Impl : ( 'drones =' ) ;
    public final void rule__CreateEnvironment__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1568:1: ( ( 'drones =' ) )
            // InternalDomainmodel.g:1569:1: ( 'drones =' )
            {
            // InternalDomainmodel.g:1569:1: ( 'drones =' )
            // InternalDomainmodel.g:1570:2: 'drones ='
            {
             before(grammarAccess.getCreateEnvironmentAccess().getDronesKeyword_9()); 
            match(input,31,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getDronesKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__9__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__10"
    // InternalDomainmodel.g:1579:1: rule__CreateEnvironment__Group__10 : rule__CreateEnvironment__Group__10__Impl rule__CreateEnvironment__Group__11 ;
    public final void rule__CreateEnvironment__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1583:1: ( rule__CreateEnvironment__Group__10__Impl rule__CreateEnvironment__Group__11 )
            // InternalDomainmodel.g:1584:2: rule__CreateEnvironment__Group__10__Impl rule__CreateEnvironment__Group__11
            {
            pushFollow(FOLLOW_4);
            rule__CreateEnvironment__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__10"


    // $ANTLR start "rule__CreateEnvironment__Group__10__Impl"
    // InternalDomainmodel.g:1591:1: rule__CreateEnvironment__Group__10__Impl : ( '[' ) ;
    public final void rule__CreateEnvironment__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1595:1: ( ( '[' ) )
            // InternalDomainmodel.g:1596:1: ( '[' )
            {
            // InternalDomainmodel.g:1596:1: ( '[' )
            // InternalDomainmodel.g:1597:2: '['
            {
             before(grammarAccess.getCreateEnvironmentAccess().getLeftSquareBracketKeyword_10()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getLeftSquareBracketKeyword_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__10__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__11"
    // InternalDomainmodel.g:1606:1: rule__CreateEnvironment__Group__11 : rule__CreateEnvironment__Group__11__Impl rule__CreateEnvironment__Group__12 ;
    public final void rule__CreateEnvironment__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1610:1: ( rule__CreateEnvironment__Group__11__Impl rule__CreateEnvironment__Group__12 )
            // InternalDomainmodel.g:1611:2: rule__CreateEnvironment__Group__11__Impl rule__CreateEnvironment__Group__12
            {
            pushFollow(FOLLOW_20);
            rule__CreateEnvironment__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__11"


    // $ANTLR start "rule__CreateEnvironment__Group__11__Impl"
    // InternalDomainmodel.g:1618:1: rule__CreateEnvironment__Group__11__Impl : ( ( rule__CreateEnvironment__DronesAssignment_11 ) ) ;
    public final void rule__CreateEnvironment__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1622:1: ( ( ( rule__CreateEnvironment__DronesAssignment_11 ) ) )
            // InternalDomainmodel.g:1623:1: ( ( rule__CreateEnvironment__DronesAssignment_11 ) )
            {
            // InternalDomainmodel.g:1623:1: ( ( rule__CreateEnvironment__DronesAssignment_11 ) )
            // InternalDomainmodel.g:1624:2: ( rule__CreateEnvironment__DronesAssignment_11 )
            {
             before(grammarAccess.getCreateEnvironmentAccess().getDronesAssignment_11()); 
            // InternalDomainmodel.g:1625:2: ( rule__CreateEnvironment__DronesAssignment_11 )
            // InternalDomainmodel.g:1625:3: rule__CreateEnvironment__DronesAssignment_11
            {
            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__DronesAssignment_11();

            state._fsp--;


            }

             after(grammarAccess.getCreateEnvironmentAccess().getDronesAssignment_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__11__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__12"
    // InternalDomainmodel.g:1633:1: rule__CreateEnvironment__Group__12 : rule__CreateEnvironment__Group__12__Impl rule__CreateEnvironment__Group__13 ;
    public final void rule__CreateEnvironment__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1637:1: ( rule__CreateEnvironment__Group__12__Impl rule__CreateEnvironment__Group__13 )
            // InternalDomainmodel.g:1638:2: rule__CreateEnvironment__Group__12__Impl rule__CreateEnvironment__Group__13
            {
            pushFollow(FOLLOW_10);
            rule__CreateEnvironment__Group__12__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__13();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__12"


    // $ANTLR start "rule__CreateEnvironment__Group__12__Impl"
    // InternalDomainmodel.g:1645:1: rule__CreateEnvironment__Group__12__Impl : ( ']' ) ;
    public final void rule__CreateEnvironment__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1649:1: ( ( ']' ) )
            // InternalDomainmodel.g:1650:1: ( ']' )
            {
            // InternalDomainmodel.g:1650:1: ( ']' )
            // InternalDomainmodel.g:1651:2: ']'
            {
             before(grammarAccess.getCreateEnvironmentAccess().getRightSquareBracketKeyword_12()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getRightSquareBracketKeyword_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__12__Impl"


    // $ANTLR start "rule__CreateEnvironment__Group__13"
    // InternalDomainmodel.g:1660:1: rule__CreateEnvironment__Group__13 : rule__CreateEnvironment__Group__13__Impl ;
    public final void rule__CreateEnvironment__Group__13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1664:1: ( rule__CreateEnvironment__Group__13__Impl )
            // InternalDomainmodel.g:1665:2: rule__CreateEnvironment__Group__13__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateEnvironment__Group__13__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__13"


    // $ANTLR start "rule__CreateEnvironment__Group__13__Impl"
    // InternalDomainmodel.g:1671:1: rule__CreateEnvironment__Group__13__Impl : ( ')' ) ;
    public final void rule__CreateEnvironment__Group__13__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1675:1: ( ( ')' ) )
            // InternalDomainmodel.g:1676:1: ( ')' )
            {
            // InternalDomainmodel.g:1676:1: ( ')' )
            // InternalDomainmodel.g:1677:2: ')'
            {
             before(grammarAccess.getCreateEnvironmentAccess().getRightParenthesisKeyword_13()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getRightParenthesisKeyword_13()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__Group__13__Impl"


    // $ANTLR start "rule__AddToEnvironment__Group__0"
    // InternalDomainmodel.g:1687:1: rule__AddToEnvironment__Group__0 : rule__AddToEnvironment__Group__0__Impl rule__AddToEnvironment__Group__1 ;
    public final void rule__AddToEnvironment__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1691:1: ( rule__AddToEnvironment__Group__0__Impl rule__AddToEnvironment__Group__1 )
            // InternalDomainmodel.g:1692:2: rule__AddToEnvironment__Group__0__Impl rule__AddToEnvironment__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__AddToEnvironment__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AddToEnvironment__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__Group__0"


    // $ANTLR start "rule__AddToEnvironment__Group__0__Impl"
    // InternalDomainmodel.g:1699:1: rule__AddToEnvironment__Group__0__Impl : ( 'add' ) ;
    public final void rule__AddToEnvironment__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1703:1: ( ( 'add' ) )
            // InternalDomainmodel.g:1704:1: ( 'add' )
            {
            // InternalDomainmodel.g:1704:1: ( 'add' )
            // InternalDomainmodel.g:1705:2: 'add'
            {
             before(grammarAccess.getAddToEnvironmentAccess().getAddKeyword_0()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getAddToEnvironmentAccess().getAddKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__Group__0__Impl"


    // $ANTLR start "rule__AddToEnvironment__Group__1"
    // InternalDomainmodel.g:1714:1: rule__AddToEnvironment__Group__1 : rule__AddToEnvironment__Group__1__Impl rule__AddToEnvironment__Group__2 ;
    public final void rule__AddToEnvironment__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1718:1: ( rule__AddToEnvironment__Group__1__Impl rule__AddToEnvironment__Group__2 )
            // InternalDomainmodel.g:1719:2: rule__AddToEnvironment__Group__1__Impl rule__AddToEnvironment__Group__2
            {
            pushFollow(FOLLOW_24);
            rule__AddToEnvironment__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AddToEnvironment__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__Group__1"


    // $ANTLR start "rule__AddToEnvironment__Group__1__Impl"
    // InternalDomainmodel.g:1726:1: rule__AddToEnvironment__Group__1__Impl : ( ( rule__AddToEnvironment__ElementAssignment_1 ) ) ;
    public final void rule__AddToEnvironment__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1730:1: ( ( ( rule__AddToEnvironment__ElementAssignment_1 ) ) )
            // InternalDomainmodel.g:1731:1: ( ( rule__AddToEnvironment__ElementAssignment_1 ) )
            {
            // InternalDomainmodel.g:1731:1: ( ( rule__AddToEnvironment__ElementAssignment_1 ) )
            // InternalDomainmodel.g:1732:2: ( rule__AddToEnvironment__ElementAssignment_1 )
            {
             before(grammarAccess.getAddToEnvironmentAccess().getElementAssignment_1()); 
            // InternalDomainmodel.g:1733:2: ( rule__AddToEnvironment__ElementAssignment_1 )
            // InternalDomainmodel.g:1733:3: rule__AddToEnvironment__ElementAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__AddToEnvironment__ElementAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getAddToEnvironmentAccess().getElementAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__Group__1__Impl"


    // $ANTLR start "rule__AddToEnvironment__Group__2"
    // InternalDomainmodel.g:1741:1: rule__AddToEnvironment__Group__2 : rule__AddToEnvironment__Group__2__Impl rule__AddToEnvironment__Group__3 ;
    public final void rule__AddToEnvironment__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1745:1: ( rule__AddToEnvironment__Group__2__Impl rule__AddToEnvironment__Group__3 )
            // InternalDomainmodel.g:1746:2: rule__AddToEnvironment__Group__2__Impl rule__AddToEnvironment__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__AddToEnvironment__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__AddToEnvironment__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__Group__2"


    // $ANTLR start "rule__AddToEnvironment__Group__2__Impl"
    // InternalDomainmodel.g:1753:1: rule__AddToEnvironment__Group__2__Impl : ( 'to' ) ;
    public final void rule__AddToEnvironment__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1757:1: ( ( 'to' ) )
            // InternalDomainmodel.g:1758:1: ( 'to' )
            {
            // InternalDomainmodel.g:1758:1: ( 'to' )
            // InternalDomainmodel.g:1759:2: 'to'
            {
             before(grammarAccess.getAddToEnvironmentAccess().getToKeyword_2()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getAddToEnvironmentAccess().getToKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__Group__2__Impl"


    // $ANTLR start "rule__AddToEnvironment__Group__3"
    // InternalDomainmodel.g:1768:1: rule__AddToEnvironment__Group__3 : rule__AddToEnvironment__Group__3__Impl ;
    public final void rule__AddToEnvironment__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1772:1: ( rule__AddToEnvironment__Group__3__Impl )
            // InternalDomainmodel.g:1773:2: rule__AddToEnvironment__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__AddToEnvironment__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__Group__3"


    // $ANTLR start "rule__AddToEnvironment__Group__3__Impl"
    // InternalDomainmodel.g:1779:1: rule__AddToEnvironment__Group__3__Impl : ( ( rule__AddToEnvironment__EnvironmentAssignment_3 ) ) ;
    public final void rule__AddToEnvironment__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1783:1: ( ( ( rule__AddToEnvironment__EnvironmentAssignment_3 ) ) )
            // InternalDomainmodel.g:1784:1: ( ( rule__AddToEnvironment__EnvironmentAssignment_3 ) )
            {
            // InternalDomainmodel.g:1784:1: ( ( rule__AddToEnvironment__EnvironmentAssignment_3 ) )
            // InternalDomainmodel.g:1785:2: ( rule__AddToEnvironment__EnvironmentAssignment_3 )
            {
             before(grammarAccess.getAddToEnvironmentAccess().getEnvironmentAssignment_3()); 
            // InternalDomainmodel.g:1786:2: ( rule__AddToEnvironment__EnvironmentAssignment_3 )
            // InternalDomainmodel.g:1786:3: rule__AddToEnvironment__EnvironmentAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__AddToEnvironment__EnvironmentAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getAddToEnvironmentAccess().getEnvironmentAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__Group__3__Impl"


    // $ANTLR start "rule__RemoveFromEnvironment__Group__0"
    // InternalDomainmodel.g:1795:1: rule__RemoveFromEnvironment__Group__0 : rule__RemoveFromEnvironment__Group__0__Impl rule__RemoveFromEnvironment__Group__1 ;
    public final void rule__RemoveFromEnvironment__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1799:1: ( rule__RemoveFromEnvironment__Group__0__Impl rule__RemoveFromEnvironment__Group__1 )
            // InternalDomainmodel.g:1800:2: rule__RemoveFromEnvironment__Group__0__Impl rule__RemoveFromEnvironment__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__RemoveFromEnvironment__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RemoveFromEnvironment__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__Group__0"


    // $ANTLR start "rule__RemoveFromEnvironment__Group__0__Impl"
    // InternalDomainmodel.g:1807:1: rule__RemoveFromEnvironment__Group__0__Impl : ( 'remove' ) ;
    public final void rule__RemoveFromEnvironment__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1811:1: ( ( 'remove' ) )
            // InternalDomainmodel.g:1812:1: ( 'remove' )
            {
            // InternalDomainmodel.g:1812:1: ( 'remove' )
            // InternalDomainmodel.g:1813:2: 'remove'
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getRemoveKeyword_0()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getRemoveFromEnvironmentAccess().getRemoveKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__Group__0__Impl"


    // $ANTLR start "rule__RemoveFromEnvironment__Group__1"
    // InternalDomainmodel.g:1822:1: rule__RemoveFromEnvironment__Group__1 : rule__RemoveFromEnvironment__Group__1__Impl rule__RemoveFromEnvironment__Group__2 ;
    public final void rule__RemoveFromEnvironment__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1826:1: ( rule__RemoveFromEnvironment__Group__1__Impl rule__RemoveFromEnvironment__Group__2 )
            // InternalDomainmodel.g:1827:2: rule__RemoveFromEnvironment__Group__1__Impl rule__RemoveFromEnvironment__Group__2
            {
            pushFollow(FOLLOW_25);
            rule__RemoveFromEnvironment__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RemoveFromEnvironment__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__Group__1"


    // $ANTLR start "rule__RemoveFromEnvironment__Group__1__Impl"
    // InternalDomainmodel.g:1834:1: rule__RemoveFromEnvironment__Group__1__Impl : ( ( rule__RemoveFromEnvironment__ElementAssignment_1 ) ) ;
    public final void rule__RemoveFromEnvironment__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1838:1: ( ( ( rule__RemoveFromEnvironment__ElementAssignment_1 ) ) )
            // InternalDomainmodel.g:1839:1: ( ( rule__RemoveFromEnvironment__ElementAssignment_1 ) )
            {
            // InternalDomainmodel.g:1839:1: ( ( rule__RemoveFromEnvironment__ElementAssignment_1 ) )
            // InternalDomainmodel.g:1840:2: ( rule__RemoveFromEnvironment__ElementAssignment_1 )
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getElementAssignment_1()); 
            // InternalDomainmodel.g:1841:2: ( rule__RemoveFromEnvironment__ElementAssignment_1 )
            // InternalDomainmodel.g:1841:3: rule__RemoveFromEnvironment__ElementAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__RemoveFromEnvironment__ElementAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getRemoveFromEnvironmentAccess().getElementAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__Group__1__Impl"


    // $ANTLR start "rule__RemoveFromEnvironment__Group__2"
    // InternalDomainmodel.g:1849:1: rule__RemoveFromEnvironment__Group__2 : rule__RemoveFromEnvironment__Group__2__Impl rule__RemoveFromEnvironment__Group__3 ;
    public final void rule__RemoveFromEnvironment__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1853:1: ( rule__RemoveFromEnvironment__Group__2__Impl rule__RemoveFromEnvironment__Group__3 )
            // InternalDomainmodel.g:1854:2: rule__RemoveFromEnvironment__Group__2__Impl rule__RemoveFromEnvironment__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__RemoveFromEnvironment__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__RemoveFromEnvironment__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__Group__2"


    // $ANTLR start "rule__RemoveFromEnvironment__Group__2__Impl"
    // InternalDomainmodel.g:1861:1: rule__RemoveFromEnvironment__Group__2__Impl : ( 'from' ) ;
    public final void rule__RemoveFromEnvironment__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1865:1: ( ( 'from' ) )
            // InternalDomainmodel.g:1866:1: ( 'from' )
            {
            // InternalDomainmodel.g:1866:1: ( 'from' )
            // InternalDomainmodel.g:1867:2: 'from'
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getFromKeyword_2()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getRemoveFromEnvironmentAccess().getFromKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__Group__2__Impl"


    // $ANTLR start "rule__RemoveFromEnvironment__Group__3"
    // InternalDomainmodel.g:1876:1: rule__RemoveFromEnvironment__Group__3 : rule__RemoveFromEnvironment__Group__3__Impl ;
    public final void rule__RemoveFromEnvironment__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1880:1: ( rule__RemoveFromEnvironment__Group__3__Impl )
            // InternalDomainmodel.g:1881:2: rule__RemoveFromEnvironment__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__RemoveFromEnvironment__Group__3__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__Group__3"


    // $ANTLR start "rule__RemoveFromEnvironment__Group__3__Impl"
    // InternalDomainmodel.g:1887:1: rule__RemoveFromEnvironment__Group__3__Impl : ( ( rule__RemoveFromEnvironment__EnvironmentAssignment_3 ) ) ;
    public final void rule__RemoveFromEnvironment__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1891:1: ( ( ( rule__RemoveFromEnvironment__EnvironmentAssignment_3 ) ) )
            // InternalDomainmodel.g:1892:1: ( ( rule__RemoveFromEnvironment__EnvironmentAssignment_3 ) )
            {
            // InternalDomainmodel.g:1892:1: ( ( rule__RemoveFromEnvironment__EnvironmentAssignment_3 ) )
            // InternalDomainmodel.g:1893:2: ( rule__RemoveFromEnvironment__EnvironmentAssignment_3 )
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getEnvironmentAssignment_3()); 
            // InternalDomainmodel.g:1894:2: ( rule__RemoveFromEnvironment__EnvironmentAssignment_3 )
            // InternalDomainmodel.g:1894:3: rule__RemoveFromEnvironment__EnvironmentAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__RemoveFromEnvironment__EnvironmentAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getRemoveFromEnvironmentAccess().getEnvironmentAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__Group__3__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__0"
    // InternalDomainmodel.g:1903:1: rule__SetDroneStart__Group__0 : rule__SetDroneStart__Group__0__Impl rule__SetDroneStart__Group__1 ;
    public final void rule__SetDroneStart__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1907:1: ( rule__SetDroneStart__Group__0__Impl rule__SetDroneStart__Group__1 )
            // InternalDomainmodel.g:1908:2: rule__SetDroneStart__Group__0__Impl rule__SetDroneStart__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__SetDroneStart__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__0"


    // $ANTLR start "rule__SetDroneStart__Group__0__Impl"
    // InternalDomainmodel.g:1915:1: rule__SetDroneStart__Group__0__Impl : ( 'set' ) ;
    public final void rule__SetDroneStart__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1919:1: ( ( 'set' ) )
            // InternalDomainmodel.g:1920:1: ( 'set' )
            {
            // InternalDomainmodel.g:1920:1: ( 'set' )
            // InternalDomainmodel.g:1921:2: 'set'
            {
             before(grammarAccess.getSetDroneStartAccess().getSetKeyword_0()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getSetKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__0__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__1"
    // InternalDomainmodel.g:1930:1: rule__SetDroneStart__Group__1 : rule__SetDroneStart__Group__1__Impl rule__SetDroneStart__Group__2 ;
    public final void rule__SetDroneStart__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1934:1: ( rule__SetDroneStart__Group__1__Impl rule__SetDroneStart__Group__2 )
            // InternalDomainmodel.g:1935:2: rule__SetDroneStart__Group__1__Impl rule__SetDroneStart__Group__2
            {
            pushFollow(FOLLOW_26);
            rule__SetDroneStart__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__1"


    // $ANTLR start "rule__SetDroneStart__Group__1__Impl"
    // InternalDomainmodel.g:1942:1: rule__SetDroneStart__Group__1__Impl : ( ( rule__SetDroneStart__DroneAssignment_1 ) ) ;
    public final void rule__SetDroneStart__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1946:1: ( ( ( rule__SetDroneStart__DroneAssignment_1 ) ) )
            // InternalDomainmodel.g:1947:1: ( ( rule__SetDroneStart__DroneAssignment_1 ) )
            {
            // InternalDomainmodel.g:1947:1: ( ( rule__SetDroneStart__DroneAssignment_1 ) )
            // InternalDomainmodel.g:1948:2: ( rule__SetDroneStart__DroneAssignment_1 )
            {
             before(grammarAccess.getSetDroneStartAccess().getDroneAssignment_1()); 
            // InternalDomainmodel.g:1949:2: ( rule__SetDroneStart__DroneAssignment_1 )
            // InternalDomainmodel.g:1949:3: rule__SetDroneStart__DroneAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneStart__DroneAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneStartAccess().getDroneAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__1__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__2"
    // InternalDomainmodel.g:1957:1: rule__SetDroneStart__Group__2 : rule__SetDroneStart__Group__2__Impl rule__SetDroneStart__Group__3 ;
    public final void rule__SetDroneStart__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1961:1: ( rule__SetDroneStart__Group__2__Impl rule__SetDroneStart__Group__3 )
            // InternalDomainmodel.g:1962:2: rule__SetDroneStart__Group__2__Impl rule__SetDroneStart__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__SetDroneStart__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__2"


    // $ANTLR start "rule__SetDroneStart__Group__2__Impl"
    // InternalDomainmodel.g:1969:1: rule__SetDroneStart__Group__2__Impl : ( 'start' ) ;
    public final void rule__SetDroneStart__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1973:1: ( ( 'start' ) )
            // InternalDomainmodel.g:1974:1: ( 'start' )
            {
            // InternalDomainmodel.g:1974:1: ( 'start' )
            // InternalDomainmodel.g:1975:2: 'start'
            {
             before(grammarAccess.getSetDroneStartAccess().getStartKeyword_2()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getStartKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__2__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__3"
    // InternalDomainmodel.g:1984:1: rule__SetDroneStart__Group__3 : rule__SetDroneStart__Group__3__Impl rule__SetDroneStart__Group__4 ;
    public final void rule__SetDroneStart__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1988:1: ( rule__SetDroneStart__Group__3__Impl rule__SetDroneStart__Group__4 )
            // InternalDomainmodel.g:1989:2: rule__SetDroneStart__Group__3__Impl rule__SetDroneStart__Group__4
            {
            pushFollow(FOLLOW_27);
            rule__SetDroneStart__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__3"


    // $ANTLR start "rule__SetDroneStart__Group__3__Impl"
    // InternalDomainmodel.g:1996:1: rule__SetDroneStart__Group__3__Impl : ( '(' ) ;
    public final void rule__SetDroneStart__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2000:1: ( ( '(' ) )
            // InternalDomainmodel.g:2001:1: ( '(' )
            {
            // InternalDomainmodel.g:2001:1: ( '(' )
            // InternalDomainmodel.g:2002:2: '('
            {
             before(grammarAccess.getSetDroneStartAccess().getLeftParenthesisKeyword_3()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getLeftParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__3__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__4"
    // InternalDomainmodel.g:2011:1: rule__SetDroneStart__Group__4 : rule__SetDroneStart__Group__4__Impl rule__SetDroneStart__Group__5 ;
    public final void rule__SetDroneStart__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2015:1: ( rule__SetDroneStart__Group__4__Impl rule__SetDroneStart__Group__5 )
            // InternalDomainmodel.g:2016:2: rule__SetDroneStart__Group__4__Impl rule__SetDroneStart__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__SetDroneStart__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__4"


    // $ANTLR start "rule__SetDroneStart__Group__4__Impl"
    // InternalDomainmodel.g:2023:1: rule__SetDroneStart__Group__4__Impl : ( 'x=' ) ;
    public final void rule__SetDroneStart__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2027:1: ( ( 'x=' ) )
            // InternalDomainmodel.g:2028:1: ( 'x=' )
            {
            // InternalDomainmodel.g:2028:1: ( 'x=' )
            // InternalDomainmodel.g:2029:2: 'x='
            {
             before(grammarAccess.getSetDroneStartAccess().getXKeyword_4()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getXKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__4__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__5"
    // InternalDomainmodel.g:2038:1: rule__SetDroneStart__Group__5 : rule__SetDroneStart__Group__5__Impl rule__SetDroneStart__Group__6 ;
    public final void rule__SetDroneStart__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2042:1: ( rule__SetDroneStart__Group__5__Impl rule__SetDroneStart__Group__6 )
            // InternalDomainmodel.g:2043:2: rule__SetDroneStart__Group__5__Impl rule__SetDroneStart__Group__6
            {
            pushFollow(FOLLOW_28);
            rule__SetDroneStart__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__5"


    // $ANTLR start "rule__SetDroneStart__Group__5__Impl"
    // InternalDomainmodel.g:2050:1: rule__SetDroneStart__Group__5__Impl : ( ( rule__SetDroneStart__XAssignment_5 ) ) ;
    public final void rule__SetDroneStart__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2054:1: ( ( ( rule__SetDroneStart__XAssignment_5 ) ) )
            // InternalDomainmodel.g:2055:1: ( ( rule__SetDroneStart__XAssignment_5 ) )
            {
            // InternalDomainmodel.g:2055:1: ( ( rule__SetDroneStart__XAssignment_5 ) )
            // InternalDomainmodel.g:2056:2: ( rule__SetDroneStart__XAssignment_5 )
            {
             before(grammarAccess.getSetDroneStartAccess().getXAssignment_5()); 
            // InternalDomainmodel.g:2057:2: ( rule__SetDroneStart__XAssignment_5 )
            // InternalDomainmodel.g:2057:3: rule__SetDroneStart__XAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneStart__XAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneStartAccess().getXAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__5__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__6"
    // InternalDomainmodel.g:2065:1: rule__SetDroneStart__Group__6 : rule__SetDroneStart__Group__6__Impl rule__SetDroneStart__Group__7 ;
    public final void rule__SetDroneStart__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2069:1: ( rule__SetDroneStart__Group__6__Impl rule__SetDroneStart__Group__7 )
            // InternalDomainmodel.g:2070:2: rule__SetDroneStart__Group__6__Impl rule__SetDroneStart__Group__7
            {
            pushFollow(FOLLOW_7);
            rule__SetDroneStart__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__6"


    // $ANTLR start "rule__SetDroneStart__Group__6__Impl"
    // InternalDomainmodel.g:2077:1: rule__SetDroneStart__Group__6__Impl : ( 'y=' ) ;
    public final void rule__SetDroneStart__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2081:1: ( ( 'y=' ) )
            // InternalDomainmodel.g:2082:1: ( 'y=' )
            {
            // InternalDomainmodel.g:2082:1: ( 'y=' )
            // InternalDomainmodel.g:2083:2: 'y='
            {
             before(grammarAccess.getSetDroneStartAccess().getYKeyword_6()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getYKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__6__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__7"
    // InternalDomainmodel.g:2092:1: rule__SetDroneStart__Group__7 : rule__SetDroneStart__Group__7__Impl rule__SetDroneStart__Group__8 ;
    public final void rule__SetDroneStart__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2096:1: ( rule__SetDroneStart__Group__7__Impl rule__SetDroneStart__Group__8 )
            // InternalDomainmodel.g:2097:2: rule__SetDroneStart__Group__7__Impl rule__SetDroneStart__Group__8
            {
            pushFollow(FOLLOW_29);
            rule__SetDroneStart__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__7"


    // $ANTLR start "rule__SetDroneStart__Group__7__Impl"
    // InternalDomainmodel.g:2104:1: rule__SetDroneStart__Group__7__Impl : ( ( rule__SetDroneStart__YAssignment_7 ) ) ;
    public final void rule__SetDroneStart__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2108:1: ( ( ( rule__SetDroneStart__YAssignment_7 ) ) )
            // InternalDomainmodel.g:2109:1: ( ( rule__SetDroneStart__YAssignment_7 ) )
            {
            // InternalDomainmodel.g:2109:1: ( ( rule__SetDroneStart__YAssignment_7 ) )
            // InternalDomainmodel.g:2110:2: ( rule__SetDroneStart__YAssignment_7 )
            {
             before(grammarAccess.getSetDroneStartAccess().getYAssignment_7()); 
            // InternalDomainmodel.g:2111:2: ( rule__SetDroneStart__YAssignment_7 )
            // InternalDomainmodel.g:2111:3: rule__SetDroneStart__YAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneStart__YAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneStartAccess().getYAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__7__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__8"
    // InternalDomainmodel.g:2119:1: rule__SetDroneStart__Group__8 : rule__SetDroneStart__Group__8__Impl rule__SetDroneStart__Group__9 ;
    public final void rule__SetDroneStart__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2123:1: ( rule__SetDroneStart__Group__8__Impl rule__SetDroneStart__Group__9 )
            // InternalDomainmodel.g:2124:2: rule__SetDroneStart__Group__8__Impl rule__SetDroneStart__Group__9
            {
            pushFollow(FOLLOW_7);
            rule__SetDroneStart__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__8"


    // $ANTLR start "rule__SetDroneStart__Group__8__Impl"
    // InternalDomainmodel.g:2131:1: rule__SetDroneStart__Group__8__Impl : ( 'z=' ) ;
    public final void rule__SetDroneStart__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2135:1: ( ( 'z=' ) )
            // InternalDomainmodel.g:2136:1: ( 'z=' )
            {
            // InternalDomainmodel.g:2136:1: ( 'z=' )
            // InternalDomainmodel.g:2137:2: 'z='
            {
             before(grammarAccess.getSetDroneStartAccess().getZKeyword_8()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getZKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__8__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__9"
    // InternalDomainmodel.g:2146:1: rule__SetDroneStart__Group__9 : rule__SetDroneStart__Group__9__Impl rule__SetDroneStart__Group__10 ;
    public final void rule__SetDroneStart__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2150:1: ( rule__SetDroneStart__Group__9__Impl rule__SetDroneStart__Group__10 )
            // InternalDomainmodel.g:2151:2: rule__SetDroneStart__Group__9__Impl rule__SetDroneStart__Group__10
            {
            pushFollow(FOLLOW_10);
            rule__SetDroneStart__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__9"


    // $ANTLR start "rule__SetDroneStart__Group__9__Impl"
    // InternalDomainmodel.g:2158:1: rule__SetDroneStart__Group__9__Impl : ( ( rule__SetDroneStart__ZAssignment_9 ) ) ;
    public final void rule__SetDroneStart__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2162:1: ( ( ( rule__SetDroneStart__ZAssignment_9 ) ) )
            // InternalDomainmodel.g:2163:1: ( ( rule__SetDroneStart__ZAssignment_9 ) )
            {
            // InternalDomainmodel.g:2163:1: ( ( rule__SetDroneStart__ZAssignment_9 ) )
            // InternalDomainmodel.g:2164:2: ( rule__SetDroneStart__ZAssignment_9 )
            {
             before(grammarAccess.getSetDroneStartAccess().getZAssignment_9()); 
            // InternalDomainmodel.g:2165:2: ( rule__SetDroneStart__ZAssignment_9 )
            // InternalDomainmodel.g:2165:3: rule__SetDroneStart__ZAssignment_9
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneStart__ZAssignment_9();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneStartAccess().getZAssignment_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__9__Impl"


    // $ANTLR start "rule__SetDroneStart__Group__10"
    // InternalDomainmodel.g:2173:1: rule__SetDroneStart__Group__10 : rule__SetDroneStart__Group__10__Impl ;
    public final void rule__SetDroneStart__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2177:1: ( rule__SetDroneStart__Group__10__Impl )
            // InternalDomainmodel.g:2178:2: rule__SetDroneStart__Group__10__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneStart__Group__10__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__10"


    // $ANTLR start "rule__SetDroneStart__Group__10__Impl"
    // InternalDomainmodel.g:2184:1: rule__SetDroneStart__Group__10__Impl : ( ')' ) ;
    public final void rule__SetDroneStart__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2188:1: ( ( ')' ) )
            // InternalDomainmodel.g:2189:1: ( ')' )
            {
            // InternalDomainmodel.g:2189:1: ( ')' )
            // InternalDomainmodel.g:2190:2: ')'
            {
             before(grammarAccess.getSetDroneStartAccess().getRightParenthesisKeyword_10()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getRightParenthesisKeyword_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__Group__10__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__0"
    // InternalDomainmodel.g:2200:1: rule__SetDroneEnd__Group__0 : rule__SetDroneEnd__Group__0__Impl rule__SetDroneEnd__Group__1 ;
    public final void rule__SetDroneEnd__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2204:1: ( rule__SetDroneEnd__Group__0__Impl rule__SetDroneEnd__Group__1 )
            // InternalDomainmodel.g:2205:2: rule__SetDroneEnd__Group__0__Impl rule__SetDroneEnd__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__SetDroneEnd__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__0"


    // $ANTLR start "rule__SetDroneEnd__Group__0__Impl"
    // InternalDomainmodel.g:2212:1: rule__SetDroneEnd__Group__0__Impl : ( 'set' ) ;
    public final void rule__SetDroneEnd__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2216:1: ( ( 'set' ) )
            // InternalDomainmodel.g:2217:1: ( 'set' )
            {
            // InternalDomainmodel.g:2217:1: ( 'set' )
            // InternalDomainmodel.g:2218:2: 'set'
            {
             before(grammarAccess.getSetDroneEndAccess().getSetKeyword_0()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getSetKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__0__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__1"
    // InternalDomainmodel.g:2227:1: rule__SetDroneEnd__Group__1 : rule__SetDroneEnd__Group__1__Impl rule__SetDroneEnd__Group__2 ;
    public final void rule__SetDroneEnd__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2231:1: ( rule__SetDroneEnd__Group__1__Impl rule__SetDroneEnd__Group__2 )
            // InternalDomainmodel.g:2232:2: rule__SetDroneEnd__Group__1__Impl rule__SetDroneEnd__Group__2
            {
            pushFollow(FOLLOW_30);
            rule__SetDroneEnd__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__1"


    // $ANTLR start "rule__SetDroneEnd__Group__1__Impl"
    // InternalDomainmodel.g:2239:1: rule__SetDroneEnd__Group__1__Impl : ( ( rule__SetDroneEnd__DroneAssignment_1 ) ) ;
    public final void rule__SetDroneEnd__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2243:1: ( ( ( rule__SetDroneEnd__DroneAssignment_1 ) ) )
            // InternalDomainmodel.g:2244:1: ( ( rule__SetDroneEnd__DroneAssignment_1 ) )
            {
            // InternalDomainmodel.g:2244:1: ( ( rule__SetDroneEnd__DroneAssignment_1 ) )
            // InternalDomainmodel.g:2245:2: ( rule__SetDroneEnd__DroneAssignment_1 )
            {
             before(grammarAccess.getSetDroneEndAccess().getDroneAssignment_1()); 
            // InternalDomainmodel.g:2246:2: ( rule__SetDroneEnd__DroneAssignment_1 )
            // InternalDomainmodel.g:2246:3: rule__SetDroneEnd__DroneAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__DroneAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneEndAccess().getDroneAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__1__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__2"
    // InternalDomainmodel.g:2254:1: rule__SetDroneEnd__Group__2 : rule__SetDroneEnd__Group__2__Impl rule__SetDroneEnd__Group__3 ;
    public final void rule__SetDroneEnd__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2258:1: ( rule__SetDroneEnd__Group__2__Impl rule__SetDroneEnd__Group__3 )
            // InternalDomainmodel.g:2259:2: rule__SetDroneEnd__Group__2__Impl rule__SetDroneEnd__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__SetDroneEnd__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__2"


    // $ANTLR start "rule__SetDroneEnd__Group__2__Impl"
    // InternalDomainmodel.g:2266:1: rule__SetDroneEnd__Group__2__Impl : ( 'end' ) ;
    public final void rule__SetDroneEnd__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2270:1: ( ( 'end' ) )
            // InternalDomainmodel.g:2271:1: ( 'end' )
            {
            // InternalDomainmodel.g:2271:1: ( 'end' )
            // InternalDomainmodel.g:2272:2: 'end'
            {
             before(grammarAccess.getSetDroneEndAccess().getEndKeyword_2()); 
            match(input,41,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getEndKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__2__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__3"
    // InternalDomainmodel.g:2281:1: rule__SetDroneEnd__Group__3 : rule__SetDroneEnd__Group__3__Impl rule__SetDroneEnd__Group__4 ;
    public final void rule__SetDroneEnd__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2285:1: ( rule__SetDroneEnd__Group__3__Impl rule__SetDroneEnd__Group__4 )
            // InternalDomainmodel.g:2286:2: rule__SetDroneEnd__Group__3__Impl rule__SetDroneEnd__Group__4
            {
            pushFollow(FOLLOW_27);
            rule__SetDroneEnd__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__3"


    // $ANTLR start "rule__SetDroneEnd__Group__3__Impl"
    // InternalDomainmodel.g:2293:1: rule__SetDroneEnd__Group__3__Impl : ( '(' ) ;
    public final void rule__SetDroneEnd__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2297:1: ( ( '(' ) )
            // InternalDomainmodel.g:2298:1: ( '(' )
            {
            // InternalDomainmodel.g:2298:1: ( '(' )
            // InternalDomainmodel.g:2299:2: '('
            {
             before(grammarAccess.getSetDroneEndAccess().getLeftParenthesisKeyword_3()); 
            match(input,12,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getLeftParenthesisKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__3__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__4"
    // InternalDomainmodel.g:2308:1: rule__SetDroneEnd__Group__4 : rule__SetDroneEnd__Group__4__Impl rule__SetDroneEnd__Group__5 ;
    public final void rule__SetDroneEnd__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2312:1: ( rule__SetDroneEnd__Group__4__Impl rule__SetDroneEnd__Group__5 )
            // InternalDomainmodel.g:2313:2: rule__SetDroneEnd__Group__4__Impl rule__SetDroneEnd__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__SetDroneEnd__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__4"


    // $ANTLR start "rule__SetDroneEnd__Group__4__Impl"
    // InternalDomainmodel.g:2320:1: rule__SetDroneEnd__Group__4__Impl : ( 'x=' ) ;
    public final void rule__SetDroneEnd__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2324:1: ( ( 'x=' ) )
            // InternalDomainmodel.g:2325:1: ( 'x=' )
            {
            // InternalDomainmodel.g:2325:1: ( 'x=' )
            // InternalDomainmodel.g:2326:2: 'x='
            {
             before(grammarAccess.getSetDroneEndAccess().getXKeyword_4()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getXKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__4__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__5"
    // InternalDomainmodel.g:2335:1: rule__SetDroneEnd__Group__5 : rule__SetDroneEnd__Group__5__Impl rule__SetDroneEnd__Group__6 ;
    public final void rule__SetDroneEnd__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2339:1: ( rule__SetDroneEnd__Group__5__Impl rule__SetDroneEnd__Group__6 )
            // InternalDomainmodel.g:2340:2: rule__SetDroneEnd__Group__5__Impl rule__SetDroneEnd__Group__6
            {
            pushFollow(FOLLOW_28);
            rule__SetDroneEnd__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__5"


    // $ANTLR start "rule__SetDroneEnd__Group__5__Impl"
    // InternalDomainmodel.g:2347:1: rule__SetDroneEnd__Group__5__Impl : ( ( rule__SetDroneEnd__XAssignment_5 ) ) ;
    public final void rule__SetDroneEnd__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2351:1: ( ( ( rule__SetDroneEnd__XAssignment_5 ) ) )
            // InternalDomainmodel.g:2352:1: ( ( rule__SetDroneEnd__XAssignment_5 ) )
            {
            // InternalDomainmodel.g:2352:1: ( ( rule__SetDroneEnd__XAssignment_5 ) )
            // InternalDomainmodel.g:2353:2: ( rule__SetDroneEnd__XAssignment_5 )
            {
             before(grammarAccess.getSetDroneEndAccess().getXAssignment_5()); 
            // InternalDomainmodel.g:2354:2: ( rule__SetDroneEnd__XAssignment_5 )
            // InternalDomainmodel.g:2354:3: rule__SetDroneEnd__XAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__XAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneEndAccess().getXAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__5__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__6"
    // InternalDomainmodel.g:2362:1: rule__SetDroneEnd__Group__6 : rule__SetDroneEnd__Group__6__Impl rule__SetDroneEnd__Group__7 ;
    public final void rule__SetDroneEnd__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2366:1: ( rule__SetDroneEnd__Group__6__Impl rule__SetDroneEnd__Group__7 )
            // InternalDomainmodel.g:2367:2: rule__SetDroneEnd__Group__6__Impl rule__SetDroneEnd__Group__7
            {
            pushFollow(FOLLOW_7);
            rule__SetDroneEnd__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__6"


    // $ANTLR start "rule__SetDroneEnd__Group__6__Impl"
    // InternalDomainmodel.g:2374:1: rule__SetDroneEnd__Group__6__Impl : ( 'y=' ) ;
    public final void rule__SetDroneEnd__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2378:1: ( ( 'y=' ) )
            // InternalDomainmodel.g:2379:1: ( 'y=' )
            {
            // InternalDomainmodel.g:2379:1: ( 'y=' )
            // InternalDomainmodel.g:2380:2: 'y='
            {
             before(grammarAccess.getSetDroneEndAccess().getYKeyword_6()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getYKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__6__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__7"
    // InternalDomainmodel.g:2389:1: rule__SetDroneEnd__Group__7 : rule__SetDroneEnd__Group__7__Impl rule__SetDroneEnd__Group__8 ;
    public final void rule__SetDroneEnd__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2393:1: ( rule__SetDroneEnd__Group__7__Impl rule__SetDroneEnd__Group__8 )
            // InternalDomainmodel.g:2394:2: rule__SetDroneEnd__Group__7__Impl rule__SetDroneEnd__Group__8
            {
            pushFollow(FOLLOW_29);
            rule__SetDroneEnd__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__7"


    // $ANTLR start "rule__SetDroneEnd__Group__7__Impl"
    // InternalDomainmodel.g:2401:1: rule__SetDroneEnd__Group__7__Impl : ( ( rule__SetDroneEnd__YAssignment_7 ) ) ;
    public final void rule__SetDroneEnd__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2405:1: ( ( ( rule__SetDroneEnd__YAssignment_7 ) ) )
            // InternalDomainmodel.g:2406:1: ( ( rule__SetDroneEnd__YAssignment_7 ) )
            {
            // InternalDomainmodel.g:2406:1: ( ( rule__SetDroneEnd__YAssignment_7 ) )
            // InternalDomainmodel.g:2407:2: ( rule__SetDroneEnd__YAssignment_7 )
            {
             before(grammarAccess.getSetDroneEndAccess().getYAssignment_7()); 
            // InternalDomainmodel.g:2408:2: ( rule__SetDroneEnd__YAssignment_7 )
            // InternalDomainmodel.g:2408:3: rule__SetDroneEnd__YAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__YAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneEndAccess().getYAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__7__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__8"
    // InternalDomainmodel.g:2416:1: rule__SetDroneEnd__Group__8 : rule__SetDroneEnd__Group__8__Impl rule__SetDroneEnd__Group__9 ;
    public final void rule__SetDroneEnd__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2420:1: ( rule__SetDroneEnd__Group__8__Impl rule__SetDroneEnd__Group__9 )
            // InternalDomainmodel.g:2421:2: rule__SetDroneEnd__Group__8__Impl rule__SetDroneEnd__Group__9
            {
            pushFollow(FOLLOW_7);
            rule__SetDroneEnd__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__8"


    // $ANTLR start "rule__SetDroneEnd__Group__8__Impl"
    // InternalDomainmodel.g:2428:1: rule__SetDroneEnd__Group__8__Impl : ( 'z=' ) ;
    public final void rule__SetDroneEnd__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2432:1: ( ( 'z=' ) )
            // InternalDomainmodel.g:2433:1: ( 'z=' )
            {
            // InternalDomainmodel.g:2433:1: ( 'z=' )
            // InternalDomainmodel.g:2434:2: 'z='
            {
             before(grammarAccess.getSetDroneEndAccess().getZKeyword_8()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getZKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__8__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__9"
    // InternalDomainmodel.g:2443:1: rule__SetDroneEnd__Group__9 : rule__SetDroneEnd__Group__9__Impl rule__SetDroneEnd__Group__10 ;
    public final void rule__SetDroneEnd__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2447:1: ( rule__SetDroneEnd__Group__9__Impl rule__SetDroneEnd__Group__10 )
            // InternalDomainmodel.g:2448:2: rule__SetDroneEnd__Group__9__Impl rule__SetDroneEnd__Group__10
            {
            pushFollow(FOLLOW_10);
            rule__SetDroneEnd__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__9"


    // $ANTLR start "rule__SetDroneEnd__Group__9__Impl"
    // InternalDomainmodel.g:2455:1: rule__SetDroneEnd__Group__9__Impl : ( ( rule__SetDroneEnd__ZAssignment_9 ) ) ;
    public final void rule__SetDroneEnd__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2459:1: ( ( ( rule__SetDroneEnd__ZAssignment_9 ) ) )
            // InternalDomainmodel.g:2460:1: ( ( rule__SetDroneEnd__ZAssignment_9 ) )
            {
            // InternalDomainmodel.g:2460:1: ( ( rule__SetDroneEnd__ZAssignment_9 ) )
            // InternalDomainmodel.g:2461:2: ( rule__SetDroneEnd__ZAssignment_9 )
            {
             before(grammarAccess.getSetDroneEndAccess().getZAssignment_9()); 
            // InternalDomainmodel.g:2462:2: ( rule__SetDroneEnd__ZAssignment_9 )
            // InternalDomainmodel.g:2462:3: rule__SetDroneEnd__ZAssignment_9
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__ZAssignment_9();

            state._fsp--;


            }

             after(grammarAccess.getSetDroneEndAccess().getZAssignment_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__9__Impl"


    // $ANTLR start "rule__SetDroneEnd__Group__10"
    // InternalDomainmodel.g:2470:1: rule__SetDroneEnd__Group__10 : rule__SetDroneEnd__Group__10__Impl ;
    public final void rule__SetDroneEnd__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2474:1: ( rule__SetDroneEnd__Group__10__Impl )
            // InternalDomainmodel.g:2475:2: rule__SetDroneEnd__Group__10__Impl
            {
            pushFollow(FOLLOW_2);
            rule__SetDroneEnd__Group__10__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__10"


    // $ANTLR start "rule__SetDroneEnd__Group__10__Impl"
    // InternalDomainmodel.g:2481:1: rule__SetDroneEnd__Group__10__Impl : ( ')' ) ;
    public final void rule__SetDroneEnd__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2485:1: ( ( ')' ) )
            // InternalDomainmodel.g:2486:1: ( ')' )
            {
            // InternalDomainmodel.g:2486:1: ( ')' )
            // InternalDomainmodel.g:2487:2: ')'
            {
             before(grammarAccess.getSetDroneEndAccess().getRightParenthesisKeyword_10()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getRightParenthesisKeyword_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__Group__10__Impl"


    // $ANTLR start "rule__DomainModel__ElementsAssignment"
    // InternalDomainmodel.g:2497:1: rule__DomainModel__ElementsAssignment : ( ruleElement ) ;
    public final void rule__DomainModel__ElementsAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2501:1: ( ( ruleElement ) )
            // InternalDomainmodel.g:2502:2: ( ruleElement )
            {
            // InternalDomainmodel.g:2502:2: ( ruleElement )
            // InternalDomainmodel.g:2503:3: ruleElement
            {
             before(grammarAccess.getDomainModelAccess().getElementsElementParserRuleCall_0()); 
            pushFollow(FOLLOW_2);
            ruleElement();

            state._fsp--;

             after(grammarAccess.getDomainModelAccess().getElementsElementParserRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__DomainModel__ElementsAssignment"


    // $ANTLR start "rule__CreateMap__NameAssignment_1"
    // InternalDomainmodel.g:2512:1: rule__CreateMap__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__CreateMap__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2516:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2517:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:2517:2: ( RULE_ID )
            // InternalDomainmodel.g:2518:3: RULE_ID
            {
             before(grammarAccess.getCreateMapAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__NameAssignment_1"


    // $ANTLR start "rule__CreateMap__XAssignment_4"
    // InternalDomainmodel.g:2527:1: rule__CreateMap__XAssignment_4 : ( RULE_INT ) ;
    public final void rule__CreateMap__XAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2531:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2532:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2532:2: ( RULE_INT )
            // InternalDomainmodel.g:2533:3: RULE_INT
            {
             before(grammarAccess.getCreateMapAccess().getXINTTerminalRuleCall_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getXINTTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__XAssignment_4"


    // $ANTLR start "rule__CreateMap__YAssignment_6"
    // InternalDomainmodel.g:2542:1: rule__CreateMap__YAssignment_6 : ( RULE_INT ) ;
    public final void rule__CreateMap__YAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2546:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2547:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2547:2: ( RULE_INT )
            // InternalDomainmodel.g:2548:3: RULE_INT
            {
             before(grammarAccess.getCreateMapAccess().getYINTTerminalRuleCall_6_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getYINTTerminalRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__YAssignment_6"


    // $ANTLR start "rule__CreateMap__ZAssignment_8"
    // InternalDomainmodel.g:2557:1: rule__CreateMap__ZAssignment_8 : ( RULE_INT ) ;
    public final void rule__CreateMap__ZAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2561:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2562:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2562:2: ( RULE_INT )
            // InternalDomainmodel.g:2563:3: RULE_INT
            {
             before(grammarAccess.getCreateMapAccess().getZINTTerminalRuleCall_8_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getZINTTerminalRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateMap__ZAssignment_8"


    // $ANTLR start "rule__CreateDrone__NameAssignment_1"
    // InternalDomainmodel.g:2572:1: rule__CreateDrone__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__CreateDrone__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2576:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2577:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:2577:2: ( RULE_ID )
            // InternalDomainmodel.g:2578:3: RULE_ID
            {
             before(grammarAccess.getCreateDroneAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__NameAssignment_1"


    // $ANTLR start "rule__CreateDrone__SpeedAssignment_4"
    // InternalDomainmodel.g:2587:1: rule__CreateDrone__SpeedAssignment_4 : ( RULE_INT ) ;
    public final void rule__CreateDrone__SpeedAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2591:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2592:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2592:2: ( RULE_INT )
            // InternalDomainmodel.g:2593:3: RULE_INT
            {
             before(grammarAccess.getCreateDroneAccess().getSpeedINTTerminalRuleCall_4_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getSpeedINTTerminalRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__SpeedAssignment_4"


    // $ANTLR start "rule__CreateDrone__WeightAssignment_6"
    // InternalDomainmodel.g:2602:1: rule__CreateDrone__WeightAssignment_6 : ( RULE_INT ) ;
    public final void rule__CreateDrone__WeightAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2606:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2607:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2607:2: ( RULE_INT )
            // InternalDomainmodel.g:2608:3: RULE_INT
            {
             before(grammarAccess.getCreateDroneAccess().getWeightINTTerminalRuleCall_6_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getWeightINTTerminalRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__WeightAssignment_6"


    // $ANTLR start "rule__CreateDrone__LiftAssignment_8"
    // InternalDomainmodel.g:2617:1: rule__CreateDrone__LiftAssignment_8 : ( RULE_INT ) ;
    public final void rule__CreateDrone__LiftAssignment_8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2621:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2622:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2622:2: ( RULE_INT )
            // InternalDomainmodel.g:2623:3: RULE_INT
            {
             before(grammarAccess.getCreateDroneAccess().getLiftINTTerminalRuleCall_8_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getLiftINTTerminalRuleCall_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__LiftAssignment_8"


    // $ANTLR start "rule__CreateDrone__EnergyAssignment_10"
    // InternalDomainmodel.g:2632:1: rule__CreateDrone__EnergyAssignment_10 : ( RULE_INT ) ;
    public final void rule__CreateDrone__EnergyAssignment_10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2636:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2637:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2637:2: ( RULE_INT )
            // InternalDomainmodel.g:2638:3: RULE_INT
            {
             before(grammarAccess.getCreateDroneAccess().getEnergyINTTerminalRuleCall_10_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getEnergyINTTerminalRuleCall_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateDrone__EnergyAssignment_10"


    // $ANTLR start "rule__CreateObstacles__NameAssignment_1"
    // InternalDomainmodel.g:2647:1: rule__CreateObstacles__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__CreateObstacles__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2651:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2652:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:2652:2: ( RULE_ID )
            // InternalDomainmodel.g:2653:3: RULE_ID
            {
             before(grammarAccess.getCreateObstaclesAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateObstaclesAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__NameAssignment_1"


    // $ANTLR start "rule__CreateObstacles__CoordinatesAssignment_3"
    // InternalDomainmodel.g:2662:1: rule__CreateObstacles__CoordinatesAssignment_3 : ( ruleCoordinates ) ;
    public final void rule__CreateObstacles__CoordinatesAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2666:1: ( ( ruleCoordinates ) )
            // InternalDomainmodel.g:2667:2: ( ruleCoordinates )
            {
            // InternalDomainmodel.g:2667:2: ( ruleCoordinates )
            // InternalDomainmodel.g:2668:3: ruleCoordinates
            {
             before(grammarAccess.getCreateObstaclesAccess().getCoordinatesCoordinatesParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleCoordinates();

            state._fsp--;

             after(grammarAccess.getCreateObstaclesAccess().getCoordinatesCoordinatesParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateObstacles__CoordinatesAssignment_3"


    // $ANTLR start "rule__Coordinates__XAssignment_1"
    // InternalDomainmodel.g:2677:1: rule__Coordinates__XAssignment_1 : ( RULE_INT ) ;
    public final void rule__Coordinates__XAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2681:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2682:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2682:2: ( RULE_INT )
            // InternalDomainmodel.g:2683:3: RULE_INT
            {
             before(grammarAccess.getCoordinatesAccess().getXINTTerminalRuleCall_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCoordinatesAccess().getXINTTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__XAssignment_1"


    // $ANTLR start "rule__Coordinates__YAssignment_3"
    // InternalDomainmodel.g:2692:1: rule__Coordinates__YAssignment_3 : ( RULE_INT ) ;
    public final void rule__Coordinates__YAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2696:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2697:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2697:2: ( RULE_INT )
            // InternalDomainmodel.g:2698:3: RULE_INT
            {
             before(grammarAccess.getCoordinatesAccess().getYINTTerminalRuleCall_3_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCoordinatesAccess().getYINTTerminalRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__YAssignment_3"


    // $ANTLR start "rule__Coordinates__ZAssignment_5"
    // InternalDomainmodel.g:2707:1: rule__Coordinates__ZAssignment_5 : ( RULE_INT ) ;
    public final void rule__Coordinates__ZAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2711:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2712:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2712:2: ( RULE_INT )
            // InternalDomainmodel.g:2713:3: RULE_INT
            {
             before(grammarAccess.getCoordinatesAccess().getZINTTerminalRuleCall_5_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCoordinatesAccess().getZINTTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Coordinates__ZAssignment_5"


    // $ANTLR start "rule__CreateEnvironment__NameAssignment_1"
    // InternalDomainmodel.g:2722:1: rule__CreateEnvironment__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__CreateEnvironment__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2726:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2727:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:2727:2: ( RULE_ID )
            // InternalDomainmodel.g:2728:3: RULE_ID
            {
             before(grammarAccess.getCreateEnvironmentAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getNameIDTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__NameAssignment_1"


    // $ANTLR start "rule__CreateEnvironment__MapAssignment_4"
    // InternalDomainmodel.g:2737:1: rule__CreateEnvironment__MapAssignment_4 : ( ( RULE_ID ) ) ;
    public final void rule__CreateEnvironment__MapAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2741:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2742:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2742:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2743:3: ( RULE_ID )
            {
             before(grammarAccess.getCreateEnvironmentAccess().getMapCreateMapCrossReference_4_0()); 
            // InternalDomainmodel.g:2744:3: ( RULE_ID )
            // InternalDomainmodel.g:2745:4: RULE_ID
            {
             before(grammarAccess.getCreateEnvironmentAccess().getMapCreateMapIDTerminalRuleCall_4_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getMapCreateMapIDTerminalRuleCall_4_0_1()); 

            }

             after(grammarAccess.getCreateEnvironmentAccess().getMapCreateMapCrossReference_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__MapAssignment_4"


    // $ANTLR start "rule__CreateEnvironment__ObstaclesAssignment_7"
    // InternalDomainmodel.g:2756:1: rule__CreateEnvironment__ObstaclesAssignment_7 : ( ( RULE_ID ) ) ;
    public final void rule__CreateEnvironment__ObstaclesAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2760:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2761:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2761:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2762:3: ( RULE_ID )
            {
             before(grammarAccess.getCreateEnvironmentAccess().getObstaclesCreateObstaclesCrossReference_7_0()); 
            // InternalDomainmodel.g:2763:3: ( RULE_ID )
            // InternalDomainmodel.g:2764:4: RULE_ID
            {
             before(grammarAccess.getCreateEnvironmentAccess().getObstaclesCreateObstaclesIDTerminalRuleCall_7_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getObstaclesCreateObstaclesIDTerminalRuleCall_7_0_1()); 

            }

             after(grammarAccess.getCreateEnvironmentAccess().getObstaclesCreateObstaclesCrossReference_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__ObstaclesAssignment_7"


    // $ANTLR start "rule__CreateEnvironment__DronesAssignment_11"
    // InternalDomainmodel.g:2775:1: rule__CreateEnvironment__DronesAssignment_11 : ( ( RULE_ID ) ) ;
    public final void rule__CreateEnvironment__DronesAssignment_11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2779:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2780:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2780:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2781:3: ( RULE_ID )
            {
             before(grammarAccess.getCreateEnvironmentAccess().getDronesCreateDroneCrossReference_11_0()); 
            // InternalDomainmodel.g:2782:3: ( RULE_ID )
            // InternalDomainmodel.g:2783:4: RULE_ID
            {
             before(grammarAccess.getCreateEnvironmentAccess().getDronesCreateDroneIDTerminalRuleCall_11_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateEnvironmentAccess().getDronesCreateDroneIDTerminalRuleCall_11_0_1()); 

            }

             after(grammarAccess.getCreateEnvironmentAccess().getDronesCreateDroneCrossReference_11_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CreateEnvironment__DronesAssignment_11"


    // $ANTLR start "rule__AddToEnvironment__ElementAssignment_1"
    // InternalDomainmodel.g:2794:1: rule__AddToEnvironment__ElementAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__AddToEnvironment__ElementAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2798:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2799:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2799:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2800:3: ( RULE_ID )
            {
             before(grammarAccess.getAddToEnvironmentAccess().getElementElementCrossReference_1_0()); 
            // InternalDomainmodel.g:2801:3: ( RULE_ID )
            // InternalDomainmodel.g:2802:4: RULE_ID
            {
             before(grammarAccess.getAddToEnvironmentAccess().getElementElementIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getAddToEnvironmentAccess().getElementElementIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getAddToEnvironmentAccess().getElementElementCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__ElementAssignment_1"


    // $ANTLR start "rule__AddToEnvironment__EnvironmentAssignment_3"
    // InternalDomainmodel.g:2813:1: rule__AddToEnvironment__EnvironmentAssignment_3 : ( ( RULE_ID ) ) ;
    public final void rule__AddToEnvironment__EnvironmentAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2817:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2818:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2818:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2819:3: ( RULE_ID )
            {
             before(grammarAccess.getAddToEnvironmentAccess().getEnvironmentCreateEnvironmentCrossReference_3_0()); 
            // InternalDomainmodel.g:2820:3: ( RULE_ID )
            // InternalDomainmodel.g:2821:4: RULE_ID
            {
             before(grammarAccess.getAddToEnvironmentAccess().getEnvironmentCreateEnvironmentIDTerminalRuleCall_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getAddToEnvironmentAccess().getEnvironmentCreateEnvironmentIDTerminalRuleCall_3_0_1()); 

            }

             after(grammarAccess.getAddToEnvironmentAccess().getEnvironmentCreateEnvironmentCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__AddToEnvironment__EnvironmentAssignment_3"


    // $ANTLR start "rule__RemoveFromEnvironment__ElementAssignment_1"
    // InternalDomainmodel.g:2832:1: rule__RemoveFromEnvironment__ElementAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__RemoveFromEnvironment__ElementAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2836:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2837:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2837:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2838:3: ( RULE_ID )
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getElementElementCrossReference_1_0()); 
            // InternalDomainmodel.g:2839:3: ( RULE_ID )
            // InternalDomainmodel.g:2840:4: RULE_ID
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getElementElementIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRemoveFromEnvironmentAccess().getElementElementIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getRemoveFromEnvironmentAccess().getElementElementCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__ElementAssignment_1"


    // $ANTLR start "rule__RemoveFromEnvironment__EnvironmentAssignment_3"
    // InternalDomainmodel.g:2851:1: rule__RemoveFromEnvironment__EnvironmentAssignment_3 : ( ( RULE_ID ) ) ;
    public final void rule__RemoveFromEnvironment__EnvironmentAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2855:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2856:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2856:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2857:3: ( RULE_ID )
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getEnvironmentCreateEnvironmentCrossReference_3_0()); 
            // InternalDomainmodel.g:2858:3: ( RULE_ID )
            // InternalDomainmodel.g:2859:4: RULE_ID
            {
             before(grammarAccess.getRemoveFromEnvironmentAccess().getEnvironmentCreateEnvironmentIDTerminalRuleCall_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getRemoveFromEnvironmentAccess().getEnvironmentCreateEnvironmentIDTerminalRuleCall_3_0_1()); 

            }

             after(grammarAccess.getRemoveFromEnvironmentAccess().getEnvironmentCreateEnvironmentCrossReference_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RemoveFromEnvironment__EnvironmentAssignment_3"


    // $ANTLR start "rule__SetDroneStart__DroneAssignment_1"
    // InternalDomainmodel.g:2870:1: rule__SetDroneStart__DroneAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__SetDroneStart__DroneAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2874:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2875:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2875:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2876:3: ( RULE_ID )
            {
             before(grammarAccess.getSetDroneStartAccess().getDroneCreateDroneCrossReference_1_0()); 
            // InternalDomainmodel.g:2877:3: ( RULE_ID )
            // InternalDomainmodel.g:2878:4: RULE_ID
            {
             before(grammarAccess.getSetDroneStartAccess().getDroneCreateDroneIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getDroneCreateDroneIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getSetDroneStartAccess().getDroneCreateDroneCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__DroneAssignment_1"


    // $ANTLR start "rule__SetDroneStart__XAssignment_5"
    // InternalDomainmodel.g:2889:1: rule__SetDroneStart__XAssignment_5 : ( RULE_INT ) ;
    public final void rule__SetDroneStart__XAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2893:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2894:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2894:2: ( RULE_INT )
            // InternalDomainmodel.g:2895:3: RULE_INT
            {
             before(grammarAccess.getSetDroneStartAccess().getXINTTerminalRuleCall_5_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getXINTTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__XAssignment_5"


    // $ANTLR start "rule__SetDroneStart__YAssignment_7"
    // InternalDomainmodel.g:2904:1: rule__SetDroneStart__YAssignment_7 : ( RULE_INT ) ;
    public final void rule__SetDroneStart__YAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2908:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2909:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2909:2: ( RULE_INT )
            // InternalDomainmodel.g:2910:3: RULE_INT
            {
             before(grammarAccess.getSetDroneStartAccess().getYINTTerminalRuleCall_7_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getYINTTerminalRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__YAssignment_7"


    // $ANTLR start "rule__SetDroneStart__ZAssignment_9"
    // InternalDomainmodel.g:2919:1: rule__SetDroneStart__ZAssignment_9 : ( RULE_INT ) ;
    public final void rule__SetDroneStart__ZAssignment_9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2923:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2924:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2924:2: ( RULE_INT )
            // InternalDomainmodel.g:2925:3: RULE_INT
            {
             before(grammarAccess.getSetDroneStartAccess().getZINTTerminalRuleCall_9_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSetDroneStartAccess().getZINTTerminalRuleCall_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneStart__ZAssignment_9"


    // $ANTLR start "rule__SetDroneEnd__DroneAssignment_1"
    // InternalDomainmodel.g:2934:1: rule__SetDroneEnd__DroneAssignment_1 : ( ( RULE_ID ) ) ;
    public final void rule__SetDroneEnd__DroneAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2938:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:2939:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:2939:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:2940:3: ( RULE_ID )
            {
             before(grammarAccess.getSetDroneEndAccess().getDroneCreateDroneCrossReference_1_0()); 
            // InternalDomainmodel.g:2941:3: ( RULE_ID )
            // InternalDomainmodel.g:2942:4: RULE_ID
            {
             before(grammarAccess.getSetDroneEndAccess().getDroneCreateDroneIDTerminalRuleCall_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getDroneCreateDroneIDTerminalRuleCall_1_0_1()); 

            }

             after(grammarAccess.getSetDroneEndAccess().getDroneCreateDroneCrossReference_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__DroneAssignment_1"


    // $ANTLR start "rule__SetDroneEnd__XAssignment_5"
    // InternalDomainmodel.g:2953:1: rule__SetDroneEnd__XAssignment_5 : ( RULE_INT ) ;
    public final void rule__SetDroneEnd__XAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2957:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2958:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2958:2: ( RULE_INT )
            // InternalDomainmodel.g:2959:3: RULE_INT
            {
             before(grammarAccess.getSetDroneEndAccess().getXINTTerminalRuleCall_5_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getXINTTerminalRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__XAssignment_5"


    // $ANTLR start "rule__SetDroneEnd__YAssignment_7"
    // InternalDomainmodel.g:2968:1: rule__SetDroneEnd__YAssignment_7 : ( RULE_INT ) ;
    public final void rule__SetDroneEnd__YAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2972:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2973:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2973:2: ( RULE_INT )
            // InternalDomainmodel.g:2974:3: RULE_INT
            {
             before(grammarAccess.getSetDroneEndAccess().getYINTTerminalRuleCall_7_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getYINTTerminalRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__YAssignment_7"


    // $ANTLR start "rule__SetDroneEnd__ZAssignment_9"
    // InternalDomainmodel.g:2983:1: rule__SetDroneEnd__ZAssignment_9 : ( RULE_INT ) ;
    public final void rule__SetDroneEnd__ZAssignment_9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2987:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2988:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:2988:2: ( RULE_INT )
            // InternalDomainmodel.g:2989:3: RULE_INT
            {
             before(grammarAccess.getSetDroneEndAccess().getZINTTerminalRuleCall_9_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getSetDroneEndAccess().getZINTTerminalRuleCall_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetDroneEnd__ZAssignment_9"

    // Delegated rules


    protected DFA2 dfa2 = new DFA2(this);
    static final String dfa_1s = "\13\uffff";
    static final String dfa_2s = "\1\13\6\uffff\1\4\1\45\2\uffff";
    static final String dfa_3s = "\1\44\6\uffff\1\4\1\51\2\uffff";
    static final String dfa_4s = "\1\uffff\1\1\1\2\1\3\1\4\1\5\1\6\2\uffff\1\7\1\10";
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
            "\1\11\3\uffff\1\12",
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
            return "327:1: rule__Element__Alternatives : ( ( ruleCreateMap ) | ( ruleCreateDrone ) | ( ruleCreateObstacles ) | ( ruleCreateEnvironment ) | ( ruleAddToEnvironment ) | ( ruleRemoveFromEnvironment ) | ( ruleSetDroneStart ) | ( ruleSetDroneEnd ) );";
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
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000002000002L});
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