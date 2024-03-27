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
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'2D'", "'3D'", "'true'", "'false'", "'('", "')'", "'create map'", "'area ='", "'create payload'", "'mass ='", "'create drone'", "'name ='", "'speed ='", "'energy ='", "'start ='", "'end ='", "'payload ='", "'config'", "'dimension'", "'create obstacle'", "'from'", "'run environment'", "'map'", "'='", "'obstacles'", "'['", "']'", "','", "'drones'", "'stats'", "'.'"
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



    // $ANTLR start "entryRuleDroneProgram"
    // InternalDomainmodel.g:53:1: entryRuleDroneProgram : ruleDroneProgram EOF ;
    public final void entryRuleDroneProgram() throws RecognitionException {
        try {
            // InternalDomainmodel.g:54:1: ( ruleDroneProgram EOF )
            // InternalDomainmodel.g:55:1: ruleDroneProgram EOF
            {
             before(grammarAccess.getDroneProgramRule()); 
            pushFollow(FOLLOW_1);
            ruleDroneProgram();

            state._fsp--;

             after(grammarAccess.getDroneProgramRule()); 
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
    // $ANTLR end "entryRuleDroneProgram"


    // $ANTLR start "ruleDroneProgram"
    // InternalDomainmodel.g:62:1: ruleDroneProgram : ( ( rule__DroneProgram__ElementsAssignment )* ) ;
    public final void ruleDroneProgram() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:66:2: ( ( ( rule__DroneProgram__ElementsAssignment )* ) )
            // InternalDomainmodel.g:67:2: ( ( rule__DroneProgram__ElementsAssignment )* )
            {
            // InternalDomainmodel.g:67:2: ( ( rule__DroneProgram__ElementsAssignment )* )
            // InternalDomainmodel.g:68:3: ( rule__DroneProgram__ElementsAssignment )*
            {
             before(grammarAccess.getDroneProgramAccess().getElementsAssignment()); 
            // InternalDomainmodel.g:69:3: ( rule__DroneProgram__ElementsAssignment )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==17||LA1_0==19||LA1_0==21||LA1_0==28||LA1_0==30||LA1_0==32) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalDomainmodel.g:69:4: rule__DroneProgram__ElementsAssignment
            	    {
            	    pushFollow(FOLLOW_3);
            	    rule__DroneProgram__ElementsAssignment();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

             after(grammarAccess.getDroneProgramAccess().getElementsAssignment()); 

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
    // $ANTLR end "ruleDroneProgram"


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


    // $ANTLR start "entryRuleCoordinates"
    // InternalDomainmodel.g:103:1: entryRuleCoordinates : ruleCoordinates EOF ;
    public final void entryRuleCoordinates() throws RecognitionException {
        try {
            // InternalDomainmodel.g:104:1: ( ruleCoordinates EOF )
            // InternalDomainmodel.g:105:1: ruleCoordinates EOF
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
    // InternalDomainmodel.g:112:1: ruleCoordinates : ( ( rule__Coordinates__Alternatives ) ) ;
    public final void ruleCoordinates() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:116:2: ( ( ( rule__Coordinates__Alternatives ) ) )
            // InternalDomainmodel.g:117:2: ( ( rule__Coordinates__Alternatives ) )
            {
            // InternalDomainmodel.g:117:2: ( ( rule__Coordinates__Alternatives ) )
            // InternalDomainmodel.g:118:3: ( rule__Coordinates__Alternatives )
            {
             before(grammarAccess.getCoordinatesAccess().getAlternatives()); 
            // InternalDomainmodel.g:119:3: ( rule__Coordinates__Alternatives )
            // InternalDomainmodel.g:119:4: rule__Coordinates__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getCoordinatesAccess().getAlternatives()); 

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


    // $ANTLR start "entryRuleCoordinates2D"
    // InternalDomainmodel.g:128:1: entryRuleCoordinates2D : ruleCoordinates2D EOF ;
    public final void entryRuleCoordinates2D() throws RecognitionException {
        try {
            // InternalDomainmodel.g:129:1: ( ruleCoordinates2D EOF )
            // InternalDomainmodel.g:130:1: ruleCoordinates2D EOF
            {
             before(grammarAccess.getCoordinates2DRule()); 
            pushFollow(FOLLOW_1);
            ruleCoordinates2D();

            state._fsp--;

             after(grammarAccess.getCoordinates2DRule()); 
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
    // $ANTLR end "entryRuleCoordinates2D"


    // $ANTLR start "ruleCoordinates2D"
    // InternalDomainmodel.g:137:1: ruleCoordinates2D : ( ( rule__Coordinates2D__Group__0 ) ) ;
    public final void ruleCoordinates2D() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:141:2: ( ( ( rule__Coordinates2D__Group__0 ) ) )
            // InternalDomainmodel.g:142:2: ( ( rule__Coordinates2D__Group__0 ) )
            {
            // InternalDomainmodel.g:142:2: ( ( rule__Coordinates2D__Group__0 ) )
            // InternalDomainmodel.g:143:3: ( rule__Coordinates2D__Group__0 )
            {
             before(grammarAccess.getCoordinates2DAccess().getGroup()); 
            // InternalDomainmodel.g:144:3: ( rule__Coordinates2D__Group__0 )
            // InternalDomainmodel.g:144:4: rule__Coordinates2D__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates2D__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCoordinates2DAccess().getGroup()); 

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
    // $ANTLR end "ruleCoordinates2D"


    // $ANTLR start "entryRuleCoordinates3D"
    // InternalDomainmodel.g:153:1: entryRuleCoordinates3D : ruleCoordinates3D EOF ;
    public final void entryRuleCoordinates3D() throws RecognitionException {
        try {
            // InternalDomainmodel.g:154:1: ( ruleCoordinates3D EOF )
            // InternalDomainmodel.g:155:1: ruleCoordinates3D EOF
            {
             before(grammarAccess.getCoordinates3DRule()); 
            pushFollow(FOLLOW_1);
            ruleCoordinates3D();

            state._fsp--;

             after(grammarAccess.getCoordinates3DRule()); 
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
    // $ANTLR end "entryRuleCoordinates3D"


    // $ANTLR start "ruleCoordinates3D"
    // InternalDomainmodel.g:162:1: ruleCoordinates3D : ( ( rule__Coordinates3D__Group__0 ) ) ;
    public final void ruleCoordinates3D() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:166:2: ( ( ( rule__Coordinates3D__Group__0 ) ) )
            // InternalDomainmodel.g:167:2: ( ( rule__Coordinates3D__Group__0 ) )
            {
            // InternalDomainmodel.g:167:2: ( ( rule__Coordinates3D__Group__0 ) )
            // InternalDomainmodel.g:168:3: ( rule__Coordinates3D__Group__0 )
            {
             before(grammarAccess.getCoordinates3DAccess().getGroup()); 
            // InternalDomainmodel.g:169:3: ( rule__Coordinates3D__Group__0 )
            // InternalDomainmodel.g:169:4: rule__Coordinates3D__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates3D__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCoordinates3DAccess().getGroup()); 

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
    // $ANTLR end "ruleCoordinates3D"


    // $ANTLR start "entryRuleCreateMap"
    // InternalDomainmodel.g:178:1: entryRuleCreateMap : ruleCreateMap EOF ;
    public final void entryRuleCreateMap() throws RecognitionException {
        try {
            // InternalDomainmodel.g:179:1: ( ruleCreateMap EOF )
            // InternalDomainmodel.g:180:1: ruleCreateMap EOF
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
    // InternalDomainmodel.g:187:1: ruleCreateMap : ( ( rule__CreateMap__Group__0 ) ) ;
    public final void ruleCreateMap() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:191:2: ( ( ( rule__CreateMap__Group__0 ) ) )
            // InternalDomainmodel.g:192:2: ( ( rule__CreateMap__Group__0 ) )
            {
            // InternalDomainmodel.g:192:2: ( ( rule__CreateMap__Group__0 ) )
            // InternalDomainmodel.g:193:3: ( rule__CreateMap__Group__0 )
            {
             before(grammarAccess.getCreateMapAccess().getGroup()); 
            // InternalDomainmodel.g:194:3: ( rule__CreateMap__Group__0 )
            // InternalDomainmodel.g:194:4: rule__CreateMap__Group__0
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


    // $ANTLR start "entryRuleCreatePayload"
    // InternalDomainmodel.g:203:1: entryRuleCreatePayload : ruleCreatePayload EOF ;
    public final void entryRuleCreatePayload() throws RecognitionException {
        try {
            // InternalDomainmodel.g:204:1: ( ruleCreatePayload EOF )
            // InternalDomainmodel.g:205:1: ruleCreatePayload EOF
            {
             before(grammarAccess.getCreatePayloadRule()); 
            pushFollow(FOLLOW_1);
            ruleCreatePayload();

            state._fsp--;

             after(grammarAccess.getCreatePayloadRule()); 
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
    // $ANTLR end "entryRuleCreatePayload"


    // $ANTLR start "ruleCreatePayload"
    // InternalDomainmodel.g:212:1: ruleCreatePayload : ( ( rule__CreatePayload__Group__0 ) ) ;
    public final void ruleCreatePayload() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:216:2: ( ( ( rule__CreatePayload__Group__0 ) ) )
            // InternalDomainmodel.g:217:2: ( ( rule__CreatePayload__Group__0 ) )
            {
            // InternalDomainmodel.g:217:2: ( ( rule__CreatePayload__Group__0 ) )
            // InternalDomainmodel.g:218:3: ( rule__CreatePayload__Group__0 )
            {
             before(grammarAccess.getCreatePayloadAccess().getGroup()); 
            // InternalDomainmodel.g:219:3: ( rule__CreatePayload__Group__0 )
            // InternalDomainmodel.g:219:4: rule__CreatePayload__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CreatePayload__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCreatePayloadAccess().getGroup()); 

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
    // $ANTLR end "ruleCreatePayload"


    // $ANTLR start "entryRuleCreateDrone"
    // InternalDomainmodel.g:228:1: entryRuleCreateDrone : ruleCreateDrone EOF ;
    public final void entryRuleCreateDrone() throws RecognitionException {
        try {
            // InternalDomainmodel.g:229:1: ( ruleCreateDrone EOF )
            // InternalDomainmodel.g:230:1: ruleCreateDrone EOF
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
    // InternalDomainmodel.g:237:1: ruleCreateDrone : ( ( rule__CreateDrone__Group__0 ) ) ;
    public final void ruleCreateDrone() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:241:2: ( ( ( rule__CreateDrone__Group__0 ) ) )
            // InternalDomainmodel.g:242:2: ( ( rule__CreateDrone__Group__0 ) )
            {
            // InternalDomainmodel.g:242:2: ( ( rule__CreateDrone__Group__0 ) )
            // InternalDomainmodel.g:243:3: ( rule__CreateDrone__Group__0 )
            {
             before(grammarAccess.getCreateDroneAccess().getGroup()); 
            // InternalDomainmodel.g:244:3: ( rule__CreateDrone__Group__0 )
            // InternalDomainmodel.g:244:4: rule__CreateDrone__Group__0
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


    // $ANTLR start "entryRuleEnvironmentDimension"
    // InternalDomainmodel.g:253:1: entryRuleEnvironmentDimension : ruleEnvironmentDimension EOF ;
    public final void entryRuleEnvironmentDimension() throws RecognitionException {
        try {
            // InternalDomainmodel.g:254:1: ( ruleEnvironmentDimension EOF )
            // InternalDomainmodel.g:255:1: ruleEnvironmentDimension EOF
            {
             before(grammarAccess.getEnvironmentDimensionRule()); 
            pushFollow(FOLLOW_1);
            ruleEnvironmentDimension();

            state._fsp--;

             after(grammarAccess.getEnvironmentDimensionRule()); 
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
    // $ANTLR end "entryRuleEnvironmentDimension"


    // $ANTLR start "ruleEnvironmentDimension"
    // InternalDomainmodel.g:262:1: ruleEnvironmentDimension : ( ( rule__EnvironmentDimension__Alternatives ) ) ;
    public final void ruleEnvironmentDimension() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:266:2: ( ( ( rule__EnvironmentDimension__Alternatives ) ) )
            // InternalDomainmodel.g:267:2: ( ( rule__EnvironmentDimension__Alternatives ) )
            {
            // InternalDomainmodel.g:267:2: ( ( rule__EnvironmentDimension__Alternatives ) )
            // InternalDomainmodel.g:268:3: ( rule__EnvironmentDimension__Alternatives )
            {
             before(grammarAccess.getEnvironmentDimensionAccess().getAlternatives()); 
            // InternalDomainmodel.g:269:3: ( rule__EnvironmentDimension__Alternatives )
            // InternalDomainmodel.g:269:4: rule__EnvironmentDimension__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__EnvironmentDimension__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getEnvironmentDimensionAccess().getAlternatives()); 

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
    // $ANTLR end "ruleEnvironmentDimension"


    // $ANTLR start "entryRuleConfigCommand"
    // InternalDomainmodel.g:278:1: entryRuleConfigCommand : ruleConfigCommand EOF ;
    public final void entryRuleConfigCommand() throws RecognitionException {
        try {
            // InternalDomainmodel.g:279:1: ( ruleConfigCommand EOF )
            // InternalDomainmodel.g:280:1: ruleConfigCommand EOF
            {
             before(grammarAccess.getConfigCommandRule()); 
            pushFollow(FOLLOW_1);
            ruleConfigCommand();

            state._fsp--;

             after(grammarAccess.getConfigCommandRule()); 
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
    // $ANTLR end "entryRuleConfigCommand"


    // $ANTLR start "ruleConfigCommand"
    // InternalDomainmodel.g:287:1: ruleConfigCommand : ( ( rule__ConfigCommand__Group__0 ) ) ;
    public final void ruleConfigCommand() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:291:2: ( ( ( rule__ConfigCommand__Group__0 ) ) )
            // InternalDomainmodel.g:292:2: ( ( rule__ConfigCommand__Group__0 ) )
            {
            // InternalDomainmodel.g:292:2: ( ( rule__ConfigCommand__Group__0 ) )
            // InternalDomainmodel.g:293:3: ( rule__ConfigCommand__Group__0 )
            {
             before(grammarAccess.getConfigCommandAccess().getGroup()); 
            // InternalDomainmodel.g:294:3: ( rule__ConfigCommand__Group__0 )
            // InternalDomainmodel.g:294:4: rule__ConfigCommand__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ConfigCommand__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getConfigCommandAccess().getGroup()); 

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
    // $ANTLR end "ruleConfigCommand"


    // $ANTLR start "entryRuleDimensionCommand"
    // InternalDomainmodel.g:303:1: entryRuleDimensionCommand : ruleDimensionCommand EOF ;
    public final void entryRuleDimensionCommand() throws RecognitionException {
        try {
            // InternalDomainmodel.g:304:1: ( ruleDimensionCommand EOF )
            // InternalDomainmodel.g:305:1: ruleDimensionCommand EOF
            {
             before(grammarAccess.getDimensionCommandRule()); 
            pushFollow(FOLLOW_1);
            ruleDimensionCommand();

            state._fsp--;

             after(grammarAccess.getDimensionCommandRule()); 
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
    // $ANTLR end "entryRuleDimensionCommand"


    // $ANTLR start "ruleDimensionCommand"
    // InternalDomainmodel.g:312:1: ruleDimensionCommand : ( ( rule__DimensionCommand__Group__0 ) ) ;
    public final void ruleDimensionCommand() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:316:2: ( ( ( rule__DimensionCommand__Group__0 ) ) )
            // InternalDomainmodel.g:317:2: ( ( rule__DimensionCommand__Group__0 ) )
            {
            // InternalDomainmodel.g:317:2: ( ( rule__DimensionCommand__Group__0 ) )
            // InternalDomainmodel.g:318:3: ( rule__DimensionCommand__Group__0 )
            {
             before(grammarAccess.getDimensionCommandAccess().getGroup()); 
            // InternalDomainmodel.g:319:3: ( rule__DimensionCommand__Group__0 )
            // InternalDomainmodel.g:319:4: rule__DimensionCommand__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__DimensionCommand__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getDimensionCommandAccess().getGroup()); 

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
    // $ANTLR end "ruleDimensionCommand"


    // $ANTLR start "entryRuleCreateObstacle"
    // InternalDomainmodel.g:328:1: entryRuleCreateObstacle : ruleCreateObstacle EOF ;
    public final void entryRuleCreateObstacle() throws RecognitionException {
        try {
            // InternalDomainmodel.g:329:1: ( ruleCreateObstacle EOF )
            // InternalDomainmodel.g:330:1: ruleCreateObstacle EOF
            {
             before(grammarAccess.getCreateObstacleRule()); 
            pushFollow(FOLLOW_1);
            ruleCreateObstacle();

            state._fsp--;

             after(grammarAccess.getCreateObstacleRule()); 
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
    // $ANTLR end "entryRuleCreateObstacle"


    // $ANTLR start "ruleCreateObstacle"
    // InternalDomainmodel.g:337:1: ruleCreateObstacle : ( ( rule__CreateObstacle__Alternatives ) ) ;
    public final void ruleCreateObstacle() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:341:2: ( ( ( rule__CreateObstacle__Alternatives ) ) )
            // InternalDomainmodel.g:342:2: ( ( rule__CreateObstacle__Alternatives ) )
            {
            // InternalDomainmodel.g:342:2: ( ( rule__CreateObstacle__Alternatives ) )
            // InternalDomainmodel.g:343:3: ( rule__CreateObstacle__Alternatives )
            {
             before(grammarAccess.getCreateObstacleAccess().getAlternatives()); 
            // InternalDomainmodel.g:344:3: ( rule__CreateObstacle__Alternatives )
            // InternalDomainmodel.g:344:4: rule__CreateObstacle__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getCreateObstacleAccess().getAlternatives()); 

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
    // $ANTLR end "ruleCreateObstacle"


    // $ANTLR start "entryRuleBuildEnvironment"
    // InternalDomainmodel.g:353:1: entryRuleBuildEnvironment : ruleBuildEnvironment EOF ;
    public final void entryRuleBuildEnvironment() throws RecognitionException {
        try {
            // InternalDomainmodel.g:354:1: ( ruleBuildEnvironment EOF )
            // InternalDomainmodel.g:355:1: ruleBuildEnvironment EOF
            {
             before(grammarAccess.getBuildEnvironmentRule()); 
            pushFollow(FOLLOW_1);
            ruleBuildEnvironment();

            state._fsp--;

             after(grammarAccess.getBuildEnvironmentRule()); 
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
    // $ANTLR end "entryRuleBuildEnvironment"


    // $ANTLR start "ruleBuildEnvironment"
    // InternalDomainmodel.g:362:1: ruleBuildEnvironment : ( ( rule__BuildEnvironment__Group__0 ) ) ;
    public final void ruleBuildEnvironment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:366:2: ( ( ( rule__BuildEnvironment__Group__0 ) ) )
            // InternalDomainmodel.g:367:2: ( ( rule__BuildEnvironment__Group__0 ) )
            {
            // InternalDomainmodel.g:367:2: ( ( rule__BuildEnvironment__Group__0 ) )
            // InternalDomainmodel.g:368:3: ( rule__BuildEnvironment__Group__0 )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getGroup()); 
            // InternalDomainmodel.g:369:3: ( rule__BuildEnvironment__Group__0 )
            // InternalDomainmodel.g:369:4: rule__BuildEnvironment__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getBuildEnvironmentAccess().getGroup()); 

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
    // $ANTLR end "ruleBuildEnvironment"


    // $ANTLR start "entryRuleBOOL"
    // InternalDomainmodel.g:378:1: entryRuleBOOL : ruleBOOL EOF ;
    public final void entryRuleBOOL() throws RecognitionException {
        try {
            // InternalDomainmodel.g:379:1: ( ruleBOOL EOF )
            // InternalDomainmodel.g:380:1: ruleBOOL EOF
            {
             before(grammarAccess.getBOOLRule()); 
            pushFollow(FOLLOW_1);
            ruleBOOL();

            state._fsp--;

             after(grammarAccess.getBOOLRule()); 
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
    // $ANTLR end "entryRuleBOOL"


    // $ANTLR start "ruleBOOL"
    // InternalDomainmodel.g:387:1: ruleBOOL : ( ( rule__BOOL__Alternatives ) ) ;
    public final void ruleBOOL() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:391:2: ( ( ( rule__BOOL__Alternatives ) ) )
            // InternalDomainmodel.g:392:2: ( ( rule__BOOL__Alternatives ) )
            {
            // InternalDomainmodel.g:392:2: ( ( rule__BOOL__Alternatives ) )
            // InternalDomainmodel.g:393:3: ( rule__BOOL__Alternatives )
            {
             before(grammarAccess.getBOOLAccess().getAlternatives()); 
            // InternalDomainmodel.g:394:3: ( rule__BOOL__Alternatives )
            // InternalDomainmodel.g:394:4: rule__BOOL__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__BOOL__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getBOOLAccess().getAlternatives()); 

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
    // $ANTLR end "ruleBOOL"


    // $ANTLR start "entryRuleFLOAT"
    // InternalDomainmodel.g:403:1: entryRuleFLOAT : ruleFLOAT EOF ;
    public final void entryRuleFLOAT() throws RecognitionException {
        try {
            // InternalDomainmodel.g:404:1: ( ruleFLOAT EOF )
            // InternalDomainmodel.g:405:1: ruleFLOAT EOF
            {
             before(grammarAccess.getFLOATRule()); 
            pushFollow(FOLLOW_1);
            ruleFLOAT();

            state._fsp--;

             after(grammarAccess.getFLOATRule()); 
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
    // $ANTLR end "entryRuleFLOAT"


    // $ANTLR start "ruleFLOAT"
    // InternalDomainmodel.g:412:1: ruleFLOAT : ( ( rule__FLOAT__Group__0 ) ) ;
    public final void ruleFLOAT() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:416:2: ( ( ( rule__FLOAT__Group__0 ) ) )
            // InternalDomainmodel.g:417:2: ( ( rule__FLOAT__Group__0 ) )
            {
            // InternalDomainmodel.g:417:2: ( ( rule__FLOAT__Group__0 ) )
            // InternalDomainmodel.g:418:3: ( rule__FLOAT__Group__0 )
            {
             before(grammarAccess.getFLOATAccess().getGroup()); 
            // InternalDomainmodel.g:419:3: ( rule__FLOAT__Group__0 )
            // InternalDomainmodel.g:419:4: rule__FLOAT__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__FLOAT__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getFLOATAccess().getGroup()); 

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
    // $ANTLR end "ruleFLOAT"


    // $ANTLR start "rule__Element__Alternatives"
    // InternalDomainmodel.g:427:1: rule__Element__Alternatives : ( ( ruleCreateMap ) | ( ruleCreateDrone ) | ( ruleCreateObstacle ) | ( ruleBuildEnvironment ) | ( ruleCreatePayload ) | ( ruleConfigCommand ) );
    public final void rule__Element__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:431:1: ( ( ruleCreateMap ) | ( ruleCreateDrone ) | ( ruleCreateObstacle ) | ( ruleBuildEnvironment ) | ( ruleCreatePayload ) | ( ruleConfigCommand ) )
            int alt2=6;
            switch ( input.LA(1) ) {
            case 17:
                {
                alt2=1;
                }
                break;
            case 21:
                {
                alt2=2;
                }
                break;
            case 30:
                {
                alt2=3;
                }
                break;
            case 32:
                {
                alt2=4;
                }
                break;
            case 19:
                {
                alt2=5;
                }
                break;
            case 28:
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
                    // InternalDomainmodel.g:432:2: ( ruleCreateMap )
                    {
                    // InternalDomainmodel.g:432:2: ( ruleCreateMap )
                    // InternalDomainmodel.g:433:3: ruleCreateMap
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
                    // InternalDomainmodel.g:438:2: ( ruleCreateDrone )
                    {
                    // InternalDomainmodel.g:438:2: ( ruleCreateDrone )
                    // InternalDomainmodel.g:439:3: ruleCreateDrone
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
                    // InternalDomainmodel.g:444:2: ( ruleCreateObstacle )
                    {
                    // InternalDomainmodel.g:444:2: ( ruleCreateObstacle )
                    // InternalDomainmodel.g:445:3: ruleCreateObstacle
                    {
                     before(grammarAccess.getElementAccess().getCreateObstacleParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleCreateObstacle();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getCreateObstacleParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalDomainmodel.g:450:2: ( ruleBuildEnvironment )
                    {
                    // InternalDomainmodel.g:450:2: ( ruleBuildEnvironment )
                    // InternalDomainmodel.g:451:3: ruleBuildEnvironment
                    {
                     before(grammarAccess.getElementAccess().getBuildEnvironmentParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleBuildEnvironment();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getBuildEnvironmentParserRuleCall_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalDomainmodel.g:456:2: ( ruleCreatePayload )
                    {
                    // InternalDomainmodel.g:456:2: ( ruleCreatePayload )
                    // InternalDomainmodel.g:457:3: ruleCreatePayload
                    {
                     before(grammarAccess.getElementAccess().getCreatePayloadParserRuleCall_4()); 
                    pushFollow(FOLLOW_2);
                    ruleCreatePayload();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getCreatePayloadParserRuleCall_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalDomainmodel.g:462:2: ( ruleConfigCommand )
                    {
                    // InternalDomainmodel.g:462:2: ( ruleConfigCommand )
                    // InternalDomainmodel.g:463:3: ruleConfigCommand
                    {
                     before(grammarAccess.getElementAccess().getConfigCommandParserRuleCall_5()); 
                    pushFollow(FOLLOW_2);
                    ruleConfigCommand();

                    state._fsp--;

                     after(grammarAccess.getElementAccess().getConfigCommandParserRuleCall_5()); 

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


    // $ANTLR start "rule__Coordinates__Alternatives"
    // InternalDomainmodel.g:472:1: rule__Coordinates__Alternatives : ( ( ruleCoordinates2D ) | ( ruleCoordinates3D ) );
    public final void rule__Coordinates__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:476:1: ( ( ruleCoordinates2D ) | ( ruleCoordinates3D ) )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==15) ) {
                int LA3_1 = input.LA(2);

                if ( (LA3_1==RULE_INT) ) {
                    int LA3_2 = input.LA(3);

                    if ( (LA3_2==RULE_INT) ) {
                        int LA3_3 = input.LA(4);

                        if ( (LA3_3==RULE_INT) ) {
                            alt3=2;
                        }
                        else if ( (LA3_3==16) ) {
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
                    // InternalDomainmodel.g:477:2: ( ruleCoordinates2D )
                    {
                    // InternalDomainmodel.g:477:2: ( ruleCoordinates2D )
                    // InternalDomainmodel.g:478:3: ruleCoordinates2D
                    {
                     before(grammarAccess.getCoordinatesAccess().getCoordinates2DParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleCoordinates2D();

                    state._fsp--;

                     after(grammarAccess.getCoordinatesAccess().getCoordinates2DParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:483:2: ( ruleCoordinates3D )
                    {
                    // InternalDomainmodel.g:483:2: ( ruleCoordinates3D )
                    // InternalDomainmodel.g:484:3: ruleCoordinates3D
                    {
                     before(grammarAccess.getCoordinatesAccess().getCoordinates3DParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleCoordinates3D();

                    state._fsp--;

                     after(grammarAccess.getCoordinatesAccess().getCoordinates3DParserRuleCall_1()); 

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
    // $ANTLR end "rule__Coordinates__Alternatives"


    // $ANTLR start "rule__EnvironmentDimension__Alternatives"
    // InternalDomainmodel.g:493:1: rule__EnvironmentDimension__Alternatives : ( ( '2D' ) | ( '3D' ) );
    public final void rule__EnvironmentDimension__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:497:1: ( ( '2D' ) | ( '3D' ) )
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==11) ) {
                alt4=1;
            }
            else if ( (LA4_0==12) ) {
                alt4=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }
            switch (alt4) {
                case 1 :
                    // InternalDomainmodel.g:498:2: ( '2D' )
                    {
                    // InternalDomainmodel.g:498:2: ( '2D' )
                    // InternalDomainmodel.g:499:3: '2D'
                    {
                     before(grammarAccess.getEnvironmentDimensionAccess().getDKeyword_0()); 
                    match(input,11,FOLLOW_2); 
                     after(grammarAccess.getEnvironmentDimensionAccess().getDKeyword_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:504:2: ( '3D' )
                    {
                    // InternalDomainmodel.g:504:2: ( '3D' )
                    // InternalDomainmodel.g:505:3: '3D'
                    {
                     before(grammarAccess.getEnvironmentDimensionAccess().getDKeyword_1()); 
                    match(input,12,FOLLOW_2); 
                     after(grammarAccess.getEnvironmentDimensionAccess().getDKeyword_1()); 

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
    // $ANTLR end "rule__EnvironmentDimension__Alternatives"


    // $ANTLR start "rule__CreateObstacle__Alternatives"
    // InternalDomainmodel.g:514:1: rule__CreateObstacle__Alternatives : ( ( ( rule__CreateObstacle__Group_0__0 ) ) | ( ( rule__CreateObstacle__Group_1__0 ) ) );
    public final void rule__CreateObstacle__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:518:1: ( ( ( rule__CreateObstacle__Group_0__0 ) ) | ( ( rule__CreateObstacle__Group_1__0 ) ) )
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==30) ) {
                int LA5_1 = input.LA(2);

                if ( (LA5_1==RULE_ID) ) {
                    int LA5_2 = input.LA(3);

                    if ( (LA5_2==15) ) {
                        alt5=1;
                    }
                    else if ( (LA5_2==31) ) {
                        alt5=2;
                    }
                    else {
                        NoViableAltException nvae =
                            new NoViableAltException("", 5, 2, input);

                        throw nvae;
                    }
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 5, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }
            switch (alt5) {
                case 1 :
                    // InternalDomainmodel.g:519:2: ( ( rule__CreateObstacle__Group_0__0 ) )
                    {
                    // InternalDomainmodel.g:519:2: ( ( rule__CreateObstacle__Group_0__0 ) )
                    // InternalDomainmodel.g:520:3: ( rule__CreateObstacle__Group_0__0 )
                    {
                     before(grammarAccess.getCreateObstacleAccess().getGroup_0()); 
                    // InternalDomainmodel.g:521:3: ( rule__CreateObstacle__Group_0__0 )
                    // InternalDomainmodel.g:521:4: rule__CreateObstacle__Group_0__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateObstacle__Group_0__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getCreateObstacleAccess().getGroup_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:525:2: ( ( rule__CreateObstacle__Group_1__0 ) )
                    {
                    // InternalDomainmodel.g:525:2: ( ( rule__CreateObstacle__Group_1__0 ) )
                    // InternalDomainmodel.g:526:3: ( rule__CreateObstacle__Group_1__0 )
                    {
                     before(grammarAccess.getCreateObstacleAccess().getGroup_1()); 
                    // InternalDomainmodel.g:527:3: ( rule__CreateObstacle__Group_1__0 )
                    // InternalDomainmodel.g:527:4: rule__CreateObstacle__Group_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateObstacle__Group_1__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getCreateObstacleAccess().getGroup_1()); 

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
    // $ANTLR end "rule__CreateObstacle__Alternatives"


    // $ANTLR start "rule__BOOL__Alternatives"
    // InternalDomainmodel.g:535:1: rule__BOOL__Alternatives : ( ( 'true' ) | ( 'false' ) );
    public final void rule__BOOL__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:539:1: ( ( 'true' ) | ( 'false' ) )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==13) ) {
                alt6=1;
            }
            else if ( (LA6_0==14) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalDomainmodel.g:540:2: ( 'true' )
                    {
                    // InternalDomainmodel.g:540:2: ( 'true' )
                    // InternalDomainmodel.g:541:3: 'true'
                    {
                     before(grammarAccess.getBOOLAccess().getTrueKeyword_0()); 
                    match(input,13,FOLLOW_2); 
                     after(grammarAccess.getBOOLAccess().getTrueKeyword_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:546:2: ( 'false' )
                    {
                    // InternalDomainmodel.g:546:2: ( 'false' )
                    // InternalDomainmodel.g:547:3: 'false'
                    {
                     before(grammarAccess.getBOOLAccess().getFalseKeyword_1()); 
                    match(input,14,FOLLOW_2); 
                     after(grammarAccess.getBOOLAccess().getFalseKeyword_1()); 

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
    // $ANTLR end "rule__BOOL__Alternatives"


    // $ANTLR start "rule__Coordinates2D__Group__0"
    // InternalDomainmodel.g:556:1: rule__Coordinates2D__Group__0 : rule__Coordinates2D__Group__0__Impl rule__Coordinates2D__Group__1 ;
    public final void rule__Coordinates2D__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:560:1: ( rule__Coordinates2D__Group__0__Impl rule__Coordinates2D__Group__1 )
            // InternalDomainmodel.g:561:2: rule__Coordinates2D__Group__0__Impl rule__Coordinates2D__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Coordinates2D__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates2D__Group__1();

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
    // $ANTLR end "rule__Coordinates2D__Group__0"


    // $ANTLR start "rule__Coordinates2D__Group__0__Impl"
    // InternalDomainmodel.g:568:1: rule__Coordinates2D__Group__0__Impl : ( '(' ) ;
    public final void rule__Coordinates2D__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:572:1: ( ( '(' ) )
            // InternalDomainmodel.g:573:1: ( '(' )
            {
            // InternalDomainmodel.g:573:1: ( '(' )
            // InternalDomainmodel.g:574:2: '('
            {
             before(grammarAccess.getCoordinates2DAccess().getLeftParenthesisKeyword_0()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getCoordinates2DAccess().getLeftParenthesisKeyword_0()); 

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
    // $ANTLR end "rule__Coordinates2D__Group__0__Impl"


    // $ANTLR start "rule__Coordinates2D__Group__1"
    // InternalDomainmodel.g:583:1: rule__Coordinates2D__Group__1 : rule__Coordinates2D__Group__1__Impl rule__Coordinates2D__Group__2 ;
    public final void rule__Coordinates2D__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:587:1: ( rule__Coordinates2D__Group__1__Impl rule__Coordinates2D__Group__2 )
            // InternalDomainmodel.g:588:2: rule__Coordinates2D__Group__1__Impl rule__Coordinates2D__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Coordinates2D__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates2D__Group__2();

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
    // $ANTLR end "rule__Coordinates2D__Group__1"


    // $ANTLR start "rule__Coordinates2D__Group__1__Impl"
    // InternalDomainmodel.g:595:1: rule__Coordinates2D__Group__1__Impl : ( ( rule__Coordinates2D__XAssignment_1 ) ) ;
    public final void rule__Coordinates2D__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:599:1: ( ( ( rule__Coordinates2D__XAssignment_1 ) ) )
            // InternalDomainmodel.g:600:1: ( ( rule__Coordinates2D__XAssignment_1 ) )
            {
            // InternalDomainmodel.g:600:1: ( ( rule__Coordinates2D__XAssignment_1 ) )
            // InternalDomainmodel.g:601:2: ( rule__Coordinates2D__XAssignment_1 )
            {
             before(grammarAccess.getCoordinates2DAccess().getXAssignment_1()); 
            // InternalDomainmodel.g:602:2: ( rule__Coordinates2D__XAssignment_1 )
            // InternalDomainmodel.g:602:3: rule__Coordinates2D__XAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates2D__XAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCoordinates2DAccess().getXAssignment_1()); 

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
    // $ANTLR end "rule__Coordinates2D__Group__1__Impl"


    // $ANTLR start "rule__Coordinates2D__Group__2"
    // InternalDomainmodel.g:610:1: rule__Coordinates2D__Group__2 : rule__Coordinates2D__Group__2__Impl rule__Coordinates2D__Group__3 ;
    public final void rule__Coordinates2D__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:614:1: ( rule__Coordinates2D__Group__2__Impl rule__Coordinates2D__Group__3 )
            // InternalDomainmodel.g:615:2: rule__Coordinates2D__Group__2__Impl rule__Coordinates2D__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Coordinates2D__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates2D__Group__3();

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
    // $ANTLR end "rule__Coordinates2D__Group__2"


    // $ANTLR start "rule__Coordinates2D__Group__2__Impl"
    // InternalDomainmodel.g:622:1: rule__Coordinates2D__Group__2__Impl : ( ( rule__Coordinates2D__YAssignment_2 ) ) ;
    public final void rule__Coordinates2D__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:626:1: ( ( ( rule__Coordinates2D__YAssignment_2 ) ) )
            // InternalDomainmodel.g:627:1: ( ( rule__Coordinates2D__YAssignment_2 ) )
            {
            // InternalDomainmodel.g:627:1: ( ( rule__Coordinates2D__YAssignment_2 ) )
            // InternalDomainmodel.g:628:2: ( rule__Coordinates2D__YAssignment_2 )
            {
             before(grammarAccess.getCoordinates2DAccess().getYAssignment_2()); 
            // InternalDomainmodel.g:629:2: ( rule__Coordinates2D__YAssignment_2 )
            // InternalDomainmodel.g:629:3: rule__Coordinates2D__YAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates2D__YAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getCoordinates2DAccess().getYAssignment_2()); 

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
    // $ANTLR end "rule__Coordinates2D__Group__2__Impl"


    // $ANTLR start "rule__Coordinates2D__Group__3"
    // InternalDomainmodel.g:637:1: rule__Coordinates2D__Group__3 : rule__Coordinates2D__Group__3__Impl ;
    public final void rule__Coordinates2D__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:641:1: ( rule__Coordinates2D__Group__3__Impl )
            // InternalDomainmodel.g:642:2: rule__Coordinates2D__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates2D__Group__3__Impl();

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
    // $ANTLR end "rule__Coordinates2D__Group__3"


    // $ANTLR start "rule__Coordinates2D__Group__3__Impl"
    // InternalDomainmodel.g:648:1: rule__Coordinates2D__Group__3__Impl : ( ')' ) ;
    public final void rule__Coordinates2D__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:652:1: ( ( ')' ) )
            // InternalDomainmodel.g:653:1: ( ')' )
            {
            // InternalDomainmodel.g:653:1: ( ')' )
            // InternalDomainmodel.g:654:2: ')'
            {
             before(grammarAccess.getCoordinates2DAccess().getRightParenthesisKeyword_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCoordinates2DAccess().getRightParenthesisKeyword_3()); 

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
    // $ANTLR end "rule__Coordinates2D__Group__3__Impl"


    // $ANTLR start "rule__Coordinates3D__Group__0"
    // InternalDomainmodel.g:664:1: rule__Coordinates3D__Group__0 : rule__Coordinates3D__Group__0__Impl rule__Coordinates3D__Group__1 ;
    public final void rule__Coordinates3D__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:668:1: ( rule__Coordinates3D__Group__0__Impl rule__Coordinates3D__Group__1 )
            // InternalDomainmodel.g:669:2: rule__Coordinates3D__Group__0__Impl rule__Coordinates3D__Group__1
            {
            pushFollow(FOLLOW_4);
            rule__Coordinates3D__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates3D__Group__1();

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
    // $ANTLR end "rule__Coordinates3D__Group__0"


    // $ANTLR start "rule__Coordinates3D__Group__0__Impl"
    // InternalDomainmodel.g:676:1: rule__Coordinates3D__Group__0__Impl : ( '(' ) ;
    public final void rule__Coordinates3D__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:680:1: ( ( '(' ) )
            // InternalDomainmodel.g:681:1: ( '(' )
            {
            // InternalDomainmodel.g:681:1: ( '(' )
            // InternalDomainmodel.g:682:2: '('
            {
             before(grammarAccess.getCoordinates3DAccess().getLeftParenthesisKeyword_0()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getCoordinates3DAccess().getLeftParenthesisKeyword_0()); 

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
    // $ANTLR end "rule__Coordinates3D__Group__0__Impl"


    // $ANTLR start "rule__Coordinates3D__Group__1"
    // InternalDomainmodel.g:691:1: rule__Coordinates3D__Group__1 : rule__Coordinates3D__Group__1__Impl rule__Coordinates3D__Group__2 ;
    public final void rule__Coordinates3D__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:695:1: ( rule__Coordinates3D__Group__1__Impl rule__Coordinates3D__Group__2 )
            // InternalDomainmodel.g:696:2: rule__Coordinates3D__Group__1__Impl rule__Coordinates3D__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Coordinates3D__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates3D__Group__2();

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
    // $ANTLR end "rule__Coordinates3D__Group__1"


    // $ANTLR start "rule__Coordinates3D__Group__1__Impl"
    // InternalDomainmodel.g:703:1: rule__Coordinates3D__Group__1__Impl : ( ( rule__Coordinates3D__XAssignment_1 ) ) ;
    public final void rule__Coordinates3D__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:707:1: ( ( ( rule__Coordinates3D__XAssignment_1 ) ) )
            // InternalDomainmodel.g:708:1: ( ( rule__Coordinates3D__XAssignment_1 ) )
            {
            // InternalDomainmodel.g:708:1: ( ( rule__Coordinates3D__XAssignment_1 ) )
            // InternalDomainmodel.g:709:2: ( rule__Coordinates3D__XAssignment_1 )
            {
             before(grammarAccess.getCoordinates3DAccess().getXAssignment_1()); 
            // InternalDomainmodel.g:710:2: ( rule__Coordinates3D__XAssignment_1 )
            // InternalDomainmodel.g:710:3: rule__Coordinates3D__XAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates3D__XAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCoordinates3DAccess().getXAssignment_1()); 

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
    // $ANTLR end "rule__Coordinates3D__Group__1__Impl"


    // $ANTLR start "rule__Coordinates3D__Group__2"
    // InternalDomainmodel.g:718:1: rule__Coordinates3D__Group__2 : rule__Coordinates3D__Group__2__Impl rule__Coordinates3D__Group__3 ;
    public final void rule__Coordinates3D__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:722:1: ( rule__Coordinates3D__Group__2__Impl rule__Coordinates3D__Group__3 )
            // InternalDomainmodel.g:723:2: rule__Coordinates3D__Group__2__Impl rule__Coordinates3D__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__Coordinates3D__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates3D__Group__3();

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
    // $ANTLR end "rule__Coordinates3D__Group__2"


    // $ANTLR start "rule__Coordinates3D__Group__2__Impl"
    // InternalDomainmodel.g:730:1: rule__Coordinates3D__Group__2__Impl : ( ( rule__Coordinates3D__YAssignment_2 ) ) ;
    public final void rule__Coordinates3D__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:734:1: ( ( ( rule__Coordinates3D__YAssignment_2 ) ) )
            // InternalDomainmodel.g:735:1: ( ( rule__Coordinates3D__YAssignment_2 ) )
            {
            // InternalDomainmodel.g:735:1: ( ( rule__Coordinates3D__YAssignment_2 ) )
            // InternalDomainmodel.g:736:2: ( rule__Coordinates3D__YAssignment_2 )
            {
             before(grammarAccess.getCoordinates3DAccess().getYAssignment_2()); 
            // InternalDomainmodel.g:737:2: ( rule__Coordinates3D__YAssignment_2 )
            // InternalDomainmodel.g:737:3: rule__Coordinates3D__YAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates3D__YAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getCoordinates3DAccess().getYAssignment_2()); 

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
    // $ANTLR end "rule__Coordinates3D__Group__2__Impl"


    // $ANTLR start "rule__Coordinates3D__Group__3"
    // InternalDomainmodel.g:745:1: rule__Coordinates3D__Group__3 : rule__Coordinates3D__Group__3__Impl rule__Coordinates3D__Group__4 ;
    public final void rule__Coordinates3D__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:749:1: ( rule__Coordinates3D__Group__3__Impl rule__Coordinates3D__Group__4 )
            // InternalDomainmodel.g:750:2: rule__Coordinates3D__Group__3__Impl rule__Coordinates3D__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__Coordinates3D__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Coordinates3D__Group__4();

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
    // $ANTLR end "rule__Coordinates3D__Group__3"


    // $ANTLR start "rule__Coordinates3D__Group__3__Impl"
    // InternalDomainmodel.g:757:1: rule__Coordinates3D__Group__3__Impl : ( ( rule__Coordinates3D__ZAssignment_3 ) ) ;
    public final void rule__Coordinates3D__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:761:1: ( ( ( rule__Coordinates3D__ZAssignment_3 ) ) )
            // InternalDomainmodel.g:762:1: ( ( rule__Coordinates3D__ZAssignment_3 ) )
            {
            // InternalDomainmodel.g:762:1: ( ( rule__Coordinates3D__ZAssignment_3 ) )
            // InternalDomainmodel.g:763:2: ( rule__Coordinates3D__ZAssignment_3 )
            {
             before(grammarAccess.getCoordinates3DAccess().getZAssignment_3()); 
            // InternalDomainmodel.g:764:2: ( rule__Coordinates3D__ZAssignment_3 )
            // InternalDomainmodel.g:764:3: rule__Coordinates3D__ZAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates3D__ZAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getCoordinates3DAccess().getZAssignment_3()); 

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
    // $ANTLR end "rule__Coordinates3D__Group__3__Impl"


    // $ANTLR start "rule__Coordinates3D__Group__4"
    // InternalDomainmodel.g:772:1: rule__Coordinates3D__Group__4 : rule__Coordinates3D__Group__4__Impl ;
    public final void rule__Coordinates3D__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:776:1: ( rule__Coordinates3D__Group__4__Impl )
            // InternalDomainmodel.g:777:2: rule__Coordinates3D__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Coordinates3D__Group__4__Impl();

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
    // $ANTLR end "rule__Coordinates3D__Group__4"


    // $ANTLR start "rule__Coordinates3D__Group__4__Impl"
    // InternalDomainmodel.g:783:1: rule__Coordinates3D__Group__4__Impl : ( ')' ) ;
    public final void rule__Coordinates3D__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:787:1: ( ( ')' ) )
            // InternalDomainmodel.g:788:1: ( ')' )
            {
            // InternalDomainmodel.g:788:1: ( ')' )
            // InternalDomainmodel.g:789:2: ')'
            {
             before(grammarAccess.getCoordinates3DAccess().getRightParenthesisKeyword_4()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCoordinates3DAccess().getRightParenthesisKeyword_4()); 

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
    // $ANTLR end "rule__Coordinates3D__Group__4__Impl"


    // $ANTLR start "rule__CreateMap__Group__0"
    // InternalDomainmodel.g:799:1: rule__CreateMap__Group__0 : rule__CreateMap__Group__0__Impl rule__CreateMap__Group__1 ;
    public final void rule__CreateMap__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:803:1: ( rule__CreateMap__Group__0__Impl rule__CreateMap__Group__1 )
            // InternalDomainmodel.g:804:2: rule__CreateMap__Group__0__Impl rule__CreateMap__Group__1
            {
            pushFollow(FOLLOW_6);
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
    // InternalDomainmodel.g:811:1: rule__CreateMap__Group__0__Impl : ( 'create map' ) ;
    public final void rule__CreateMap__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:815:1: ( ( 'create map' ) )
            // InternalDomainmodel.g:816:1: ( 'create map' )
            {
            // InternalDomainmodel.g:816:1: ( 'create map' )
            // InternalDomainmodel.g:817:2: 'create map'
            {
             before(grammarAccess.getCreateMapAccess().getCreateMapKeyword_0()); 
            match(input,17,FOLLOW_2); 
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
    // InternalDomainmodel.g:826:1: rule__CreateMap__Group__1 : rule__CreateMap__Group__1__Impl rule__CreateMap__Group__2 ;
    public final void rule__CreateMap__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:830:1: ( rule__CreateMap__Group__1__Impl rule__CreateMap__Group__2 )
            // InternalDomainmodel.g:831:2: rule__CreateMap__Group__1__Impl rule__CreateMap__Group__2
            {
            pushFollow(FOLLOW_7);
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
    // InternalDomainmodel.g:838:1: rule__CreateMap__Group__1__Impl : ( ( rule__CreateMap__NameAssignment_1 ) ) ;
    public final void rule__CreateMap__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:842:1: ( ( ( rule__CreateMap__NameAssignment_1 ) ) )
            // InternalDomainmodel.g:843:1: ( ( rule__CreateMap__NameAssignment_1 ) )
            {
            // InternalDomainmodel.g:843:1: ( ( rule__CreateMap__NameAssignment_1 ) )
            // InternalDomainmodel.g:844:2: ( rule__CreateMap__NameAssignment_1 )
            {
             before(grammarAccess.getCreateMapAccess().getNameAssignment_1()); 
            // InternalDomainmodel.g:845:2: ( rule__CreateMap__NameAssignment_1 )
            // InternalDomainmodel.g:845:3: rule__CreateMap__NameAssignment_1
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
    // InternalDomainmodel.g:853:1: rule__CreateMap__Group__2 : rule__CreateMap__Group__2__Impl rule__CreateMap__Group__3 ;
    public final void rule__CreateMap__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:857:1: ( rule__CreateMap__Group__2__Impl rule__CreateMap__Group__3 )
            // InternalDomainmodel.g:858:2: rule__CreateMap__Group__2__Impl rule__CreateMap__Group__3
            {
            pushFollow(FOLLOW_8);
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
    // InternalDomainmodel.g:865:1: rule__CreateMap__Group__2__Impl : ( '(' ) ;
    public final void rule__CreateMap__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:869:1: ( ( '(' ) )
            // InternalDomainmodel.g:870:1: ( '(' )
            {
            // InternalDomainmodel.g:870:1: ( '(' )
            // InternalDomainmodel.g:871:2: '('
            {
             before(grammarAccess.getCreateMapAccess().getLeftParenthesisKeyword_2()); 
            match(input,15,FOLLOW_2); 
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
    // InternalDomainmodel.g:880:1: rule__CreateMap__Group__3 : rule__CreateMap__Group__3__Impl rule__CreateMap__Group__4 ;
    public final void rule__CreateMap__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:884:1: ( rule__CreateMap__Group__3__Impl rule__CreateMap__Group__4 )
            // InternalDomainmodel.g:885:2: rule__CreateMap__Group__3__Impl rule__CreateMap__Group__4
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
    // InternalDomainmodel.g:892:1: rule__CreateMap__Group__3__Impl : ( 'area =' ) ;
    public final void rule__CreateMap__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:896:1: ( ( 'area =' ) )
            // InternalDomainmodel.g:897:1: ( 'area =' )
            {
            // InternalDomainmodel.g:897:1: ( 'area =' )
            // InternalDomainmodel.g:898:2: 'area ='
            {
             before(grammarAccess.getCreateMapAccess().getAreaKeyword_3()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getAreaKeyword_3()); 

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
    // InternalDomainmodel.g:907:1: rule__CreateMap__Group__4 : rule__CreateMap__Group__4__Impl rule__CreateMap__Group__5 ;
    public final void rule__CreateMap__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:911:1: ( rule__CreateMap__Group__4__Impl rule__CreateMap__Group__5 )
            // InternalDomainmodel.g:912:2: rule__CreateMap__Group__4__Impl rule__CreateMap__Group__5
            {
            pushFollow(FOLLOW_5);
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
    // InternalDomainmodel.g:919:1: rule__CreateMap__Group__4__Impl : ( ( rule__CreateMap__AreaAssignment_4 ) ) ;
    public final void rule__CreateMap__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:923:1: ( ( ( rule__CreateMap__AreaAssignment_4 ) ) )
            // InternalDomainmodel.g:924:1: ( ( rule__CreateMap__AreaAssignment_4 ) )
            {
            // InternalDomainmodel.g:924:1: ( ( rule__CreateMap__AreaAssignment_4 ) )
            // InternalDomainmodel.g:925:2: ( rule__CreateMap__AreaAssignment_4 )
            {
             before(grammarAccess.getCreateMapAccess().getAreaAssignment_4()); 
            // InternalDomainmodel.g:926:2: ( rule__CreateMap__AreaAssignment_4 )
            // InternalDomainmodel.g:926:3: rule__CreateMap__AreaAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__CreateMap__AreaAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getCreateMapAccess().getAreaAssignment_4()); 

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
    // InternalDomainmodel.g:934:1: rule__CreateMap__Group__5 : rule__CreateMap__Group__5__Impl ;
    public final void rule__CreateMap__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:938:1: ( rule__CreateMap__Group__5__Impl )
            // InternalDomainmodel.g:939:2: rule__CreateMap__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateMap__Group__5__Impl();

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
    // InternalDomainmodel.g:945:1: rule__CreateMap__Group__5__Impl : ( ')' ) ;
    public final void rule__CreateMap__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:949:1: ( ( ')' ) )
            // InternalDomainmodel.g:950:1: ( ')' )
            {
            // InternalDomainmodel.g:950:1: ( ')' )
            // InternalDomainmodel.g:951:2: ')'
            {
             before(grammarAccess.getCreateMapAccess().getRightParenthesisKeyword_5()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCreateMapAccess().getRightParenthesisKeyword_5()); 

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


    // $ANTLR start "rule__CreatePayload__Group__0"
    // InternalDomainmodel.g:961:1: rule__CreatePayload__Group__0 : rule__CreatePayload__Group__0__Impl rule__CreatePayload__Group__1 ;
    public final void rule__CreatePayload__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:965:1: ( rule__CreatePayload__Group__0__Impl rule__CreatePayload__Group__1 )
            // InternalDomainmodel.g:966:2: rule__CreatePayload__Group__0__Impl rule__CreatePayload__Group__1
            {
            pushFollow(FOLLOW_6);
            rule__CreatePayload__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreatePayload__Group__1();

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
    // $ANTLR end "rule__CreatePayload__Group__0"


    // $ANTLR start "rule__CreatePayload__Group__0__Impl"
    // InternalDomainmodel.g:973:1: rule__CreatePayload__Group__0__Impl : ( 'create payload' ) ;
    public final void rule__CreatePayload__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:977:1: ( ( 'create payload' ) )
            // InternalDomainmodel.g:978:1: ( 'create payload' )
            {
            // InternalDomainmodel.g:978:1: ( 'create payload' )
            // InternalDomainmodel.g:979:2: 'create payload'
            {
             before(grammarAccess.getCreatePayloadAccess().getCreatePayloadKeyword_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getCreatePayloadAccess().getCreatePayloadKeyword_0()); 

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
    // $ANTLR end "rule__CreatePayload__Group__0__Impl"


    // $ANTLR start "rule__CreatePayload__Group__1"
    // InternalDomainmodel.g:988:1: rule__CreatePayload__Group__1 : rule__CreatePayload__Group__1__Impl rule__CreatePayload__Group__2 ;
    public final void rule__CreatePayload__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:992:1: ( rule__CreatePayload__Group__1__Impl rule__CreatePayload__Group__2 )
            // InternalDomainmodel.g:993:2: rule__CreatePayload__Group__1__Impl rule__CreatePayload__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__CreatePayload__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreatePayload__Group__2();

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
    // $ANTLR end "rule__CreatePayload__Group__1"


    // $ANTLR start "rule__CreatePayload__Group__1__Impl"
    // InternalDomainmodel.g:1000:1: rule__CreatePayload__Group__1__Impl : ( ( rule__CreatePayload__NameAssignment_1 ) ) ;
    public final void rule__CreatePayload__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1004:1: ( ( ( rule__CreatePayload__NameAssignment_1 ) ) )
            // InternalDomainmodel.g:1005:1: ( ( rule__CreatePayload__NameAssignment_1 ) )
            {
            // InternalDomainmodel.g:1005:1: ( ( rule__CreatePayload__NameAssignment_1 ) )
            // InternalDomainmodel.g:1006:2: ( rule__CreatePayload__NameAssignment_1 )
            {
             before(grammarAccess.getCreatePayloadAccess().getNameAssignment_1()); 
            // InternalDomainmodel.g:1007:2: ( rule__CreatePayload__NameAssignment_1 )
            // InternalDomainmodel.g:1007:3: rule__CreatePayload__NameAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__CreatePayload__NameAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCreatePayloadAccess().getNameAssignment_1()); 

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
    // $ANTLR end "rule__CreatePayload__Group__1__Impl"


    // $ANTLR start "rule__CreatePayload__Group__2"
    // InternalDomainmodel.g:1015:1: rule__CreatePayload__Group__2 : rule__CreatePayload__Group__2__Impl rule__CreatePayload__Group__3 ;
    public final void rule__CreatePayload__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1019:1: ( rule__CreatePayload__Group__2__Impl rule__CreatePayload__Group__3 )
            // InternalDomainmodel.g:1020:2: rule__CreatePayload__Group__2__Impl rule__CreatePayload__Group__3
            {
            pushFollow(FOLLOW_9);
            rule__CreatePayload__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreatePayload__Group__3();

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
    // $ANTLR end "rule__CreatePayload__Group__2"


    // $ANTLR start "rule__CreatePayload__Group__2__Impl"
    // InternalDomainmodel.g:1027:1: rule__CreatePayload__Group__2__Impl : ( '(' ) ;
    public final void rule__CreatePayload__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1031:1: ( ( '(' ) )
            // InternalDomainmodel.g:1032:1: ( '(' )
            {
            // InternalDomainmodel.g:1032:1: ( '(' )
            // InternalDomainmodel.g:1033:2: '('
            {
             before(grammarAccess.getCreatePayloadAccess().getLeftParenthesisKeyword_2()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getCreatePayloadAccess().getLeftParenthesisKeyword_2()); 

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
    // $ANTLR end "rule__CreatePayload__Group__2__Impl"


    // $ANTLR start "rule__CreatePayload__Group__3"
    // InternalDomainmodel.g:1042:1: rule__CreatePayload__Group__3 : rule__CreatePayload__Group__3__Impl rule__CreatePayload__Group__4 ;
    public final void rule__CreatePayload__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1046:1: ( rule__CreatePayload__Group__3__Impl rule__CreatePayload__Group__4 )
            // InternalDomainmodel.g:1047:2: rule__CreatePayload__Group__3__Impl rule__CreatePayload__Group__4
            {
            pushFollow(FOLLOW_9);
            rule__CreatePayload__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreatePayload__Group__4();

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
    // $ANTLR end "rule__CreatePayload__Group__3"


    // $ANTLR start "rule__CreatePayload__Group__3__Impl"
    // InternalDomainmodel.g:1054:1: rule__CreatePayload__Group__3__Impl : ( ( rule__CreatePayload__Group_3__0 )? ) ;
    public final void rule__CreatePayload__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1058:1: ( ( ( rule__CreatePayload__Group_3__0 )? ) )
            // InternalDomainmodel.g:1059:1: ( ( rule__CreatePayload__Group_3__0 )? )
            {
            // InternalDomainmodel.g:1059:1: ( ( rule__CreatePayload__Group_3__0 )? )
            // InternalDomainmodel.g:1060:2: ( rule__CreatePayload__Group_3__0 )?
            {
             before(grammarAccess.getCreatePayloadAccess().getGroup_3()); 
            // InternalDomainmodel.g:1061:2: ( rule__CreatePayload__Group_3__0 )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==20) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalDomainmodel.g:1061:3: rule__CreatePayload__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreatePayload__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCreatePayloadAccess().getGroup_3()); 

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
    // $ANTLR end "rule__CreatePayload__Group__3__Impl"


    // $ANTLR start "rule__CreatePayload__Group__4"
    // InternalDomainmodel.g:1069:1: rule__CreatePayload__Group__4 : rule__CreatePayload__Group__4__Impl ;
    public final void rule__CreatePayload__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1073:1: ( rule__CreatePayload__Group__4__Impl )
            // InternalDomainmodel.g:1074:2: rule__CreatePayload__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreatePayload__Group__4__Impl();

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
    // $ANTLR end "rule__CreatePayload__Group__4"


    // $ANTLR start "rule__CreatePayload__Group__4__Impl"
    // InternalDomainmodel.g:1080:1: rule__CreatePayload__Group__4__Impl : ( ')' ) ;
    public final void rule__CreatePayload__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1084:1: ( ( ')' ) )
            // InternalDomainmodel.g:1085:1: ( ')' )
            {
            // InternalDomainmodel.g:1085:1: ( ')' )
            // InternalDomainmodel.g:1086:2: ')'
            {
             before(grammarAccess.getCreatePayloadAccess().getRightParenthesisKeyword_4()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCreatePayloadAccess().getRightParenthesisKeyword_4()); 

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
    // $ANTLR end "rule__CreatePayload__Group__4__Impl"


    // $ANTLR start "rule__CreatePayload__Group_3__0"
    // InternalDomainmodel.g:1096:1: rule__CreatePayload__Group_3__0 : rule__CreatePayload__Group_3__0__Impl rule__CreatePayload__Group_3__1 ;
    public final void rule__CreatePayload__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1100:1: ( rule__CreatePayload__Group_3__0__Impl rule__CreatePayload__Group_3__1 )
            // InternalDomainmodel.g:1101:2: rule__CreatePayload__Group_3__0__Impl rule__CreatePayload__Group_3__1
            {
            pushFollow(FOLLOW_4);
            rule__CreatePayload__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreatePayload__Group_3__1();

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
    // $ANTLR end "rule__CreatePayload__Group_3__0"


    // $ANTLR start "rule__CreatePayload__Group_3__0__Impl"
    // InternalDomainmodel.g:1108:1: rule__CreatePayload__Group_3__0__Impl : ( 'mass =' ) ;
    public final void rule__CreatePayload__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1112:1: ( ( 'mass =' ) )
            // InternalDomainmodel.g:1113:1: ( 'mass =' )
            {
            // InternalDomainmodel.g:1113:1: ( 'mass =' )
            // InternalDomainmodel.g:1114:2: 'mass ='
            {
             before(grammarAccess.getCreatePayloadAccess().getMassKeyword_3_0()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getCreatePayloadAccess().getMassKeyword_3_0()); 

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
    // $ANTLR end "rule__CreatePayload__Group_3__0__Impl"


    // $ANTLR start "rule__CreatePayload__Group_3__1"
    // InternalDomainmodel.g:1123:1: rule__CreatePayload__Group_3__1 : rule__CreatePayload__Group_3__1__Impl ;
    public final void rule__CreatePayload__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1127:1: ( rule__CreatePayload__Group_3__1__Impl )
            // InternalDomainmodel.g:1128:2: rule__CreatePayload__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreatePayload__Group_3__1__Impl();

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
    // $ANTLR end "rule__CreatePayload__Group_3__1"


    // $ANTLR start "rule__CreatePayload__Group_3__1__Impl"
    // InternalDomainmodel.g:1134:1: rule__CreatePayload__Group_3__1__Impl : ( ( rule__CreatePayload__MassAssignment_3_1 ) ) ;
    public final void rule__CreatePayload__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1138:1: ( ( ( rule__CreatePayload__MassAssignment_3_1 ) ) )
            // InternalDomainmodel.g:1139:1: ( ( rule__CreatePayload__MassAssignment_3_1 ) )
            {
            // InternalDomainmodel.g:1139:1: ( ( rule__CreatePayload__MassAssignment_3_1 ) )
            // InternalDomainmodel.g:1140:2: ( rule__CreatePayload__MassAssignment_3_1 )
            {
             before(grammarAccess.getCreatePayloadAccess().getMassAssignment_3_1()); 
            // InternalDomainmodel.g:1141:2: ( rule__CreatePayload__MassAssignment_3_1 )
            // InternalDomainmodel.g:1141:3: rule__CreatePayload__MassAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__CreatePayload__MassAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getCreatePayloadAccess().getMassAssignment_3_1()); 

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
    // $ANTLR end "rule__CreatePayload__Group_3__1__Impl"


    // $ANTLR start "rule__CreateDrone__Group__0"
    // InternalDomainmodel.g:1150:1: rule__CreateDrone__Group__0 : rule__CreateDrone__Group__0__Impl rule__CreateDrone__Group__1 ;
    public final void rule__CreateDrone__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1154:1: ( rule__CreateDrone__Group__0__Impl rule__CreateDrone__Group__1 )
            // InternalDomainmodel.g:1155:2: rule__CreateDrone__Group__0__Impl rule__CreateDrone__Group__1
            {
            pushFollow(FOLLOW_6);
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
    // InternalDomainmodel.g:1162:1: rule__CreateDrone__Group__0__Impl : ( 'create drone' ) ;
    public final void rule__CreateDrone__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1166:1: ( ( 'create drone' ) )
            // InternalDomainmodel.g:1167:1: ( 'create drone' )
            {
            // InternalDomainmodel.g:1167:1: ( 'create drone' )
            // InternalDomainmodel.g:1168:2: 'create drone'
            {
             before(grammarAccess.getCreateDroneAccess().getCreateDroneKeyword_0()); 
            match(input,21,FOLLOW_2); 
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
    // InternalDomainmodel.g:1177:1: rule__CreateDrone__Group__1 : rule__CreateDrone__Group__1__Impl rule__CreateDrone__Group__2 ;
    public final void rule__CreateDrone__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1181:1: ( rule__CreateDrone__Group__1__Impl rule__CreateDrone__Group__2 )
            // InternalDomainmodel.g:1182:2: rule__CreateDrone__Group__1__Impl rule__CreateDrone__Group__2
            {
            pushFollow(FOLLOW_7);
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
    // InternalDomainmodel.g:1189:1: rule__CreateDrone__Group__1__Impl : ( ( rule__CreateDrone__NameAssignment_1 ) ) ;
    public final void rule__CreateDrone__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1193:1: ( ( ( rule__CreateDrone__NameAssignment_1 ) ) )
            // InternalDomainmodel.g:1194:1: ( ( rule__CreateDrone__NameAssignment_1 ) )
            {
            // InternalDomainmodel.g:1194:1: ( ( rule__CreateDrone__NameAssignment_1 ) )
            // InternalDomainmodel.g:1195:2: ( rule__CreateDrone__NameAssignment_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getNameAssignment_1()); 
            // InternalDomainmodel.g:1196:2: ( rule__CreateDrone__NameAssignment_1 )
            // InternalDomainmodel.g:1196:3: rule__CreateDrone__NameAssignment_1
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
    // InternalDomainmodel.g:1204:1: rule__CreateDrone__Group__2 : rule__CreateDrone__Group__2__Impl rule__CreateDrone__Group__3 ;
    public final void rule__CreateDrone__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1208:1: ( rule__CreateDrone__Group__2__Impl rule__CreateDrone__Group__3 )
            // InternalDomainmodel.g:1209:2: rule__CreateDrone__Group__2__Impl rule__CreateDrone__Group__3
            {
            pushFollow(FOLLOW_10);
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
    // InternalDomainmodel.g:1216:1: rule__CreateDrone__Group__2__Impl : ( '(' ) ;
    public final void rule__CreateDrone__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1220:1: ( ( '(' ) )
            // InternalDomainmodel.g:1221:1: ( '(' )
            {
            // InternalDomainmodel.g:1221:1: ( '(' )
            // InternalDomainmodel.g:1222:2: '('
            {
             before(grammarAccess.getCreateDroneAccess().getLeftParenthesisKeyword_2()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getLeftParenthesisKeyword_2()); 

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
    // InternalDomainmodel.g:1231:1: rule__CreateDrone__Group__3 : rule__CreateDrone__Group__3__Impl rule__CreateDrone__Group__4 ;
    public final void rule__CreateDrone__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1235:1: ( rule__CreateDrone__Group__3__Impl rule__CreateDrone__Group__4 )
            // InternalDomainmodel.g:1236:2: rule__CreateDrone__Group__3__Impl rule__CreateDrone__Group__4
            {
            pushFollow(FOLLOW_10);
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
    // InternalDomainmodel.g:1243:1: rule__CreateDrone__Group__3__Impl : ( ( rule__CreateDrone__Group_3__0 )? ) ;
    public final void rule__CreateDrone__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1247:1: ( ( ( rule__CreateDrone__Group_3__0 )? ) )
            // InternalDomainmodel.g:1248:1: ( ( rule__CreateDrone__Group_3__0 )? )
            {
            // InternalDomainmodel.g:1248:1: ( ( rule__CreateDrone__Group_3__0 )? )
            // InternalDomainmodel.g:1249:2: ( rule__CreateDrone__Group_3__0 )?
            {
             before(grammarAccess.getCreateDroneAccess().getGroup_3()); 
            // InternalDomainmodel.g:1250:2: ( rule__CreateDrone__Group_3__0 )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==22) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalDomainmodel.g:1250:3: rule__CreateDrone__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateDrone__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCreateDroneAccess().getGroup_3()); 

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
    // InternalDomainmodel.g:1258:1: rule__CreateDrone__Group__4 : rule__CreateDrone__Group__4__Impl rule__CreateDrone__Group__5 ;
    public final void rule__CreateDrone__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1262:1: ( rule__CreateDrone__Group__4__Impl rule__CreateDrone__Group__5 )
            // InternalDomainmodel.g:1263:2: rule__CreateDrone__Group__4__Impl rule__CreateDrone__Group__5
            {
            pushFollow(FOLLOW_10);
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
    // InternalDomainmodel.g:1270:1: rule__CreateDrone__Group__4__Impl : ( ( rule__CreateDrone__Group_4__0 )? ) ;
    public final void rule__CreateDrone__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1274:1: ( ( ( rule__CreateDrone__Group_4__0 )? ) )
            // InternalDomainmodel.g:1275:1: ( ( rule__CreateDrone__Group_4__0 )? )
            {
            // InternalDomainmodel.g:1275:1: ( ( rule__CreateDrone__Group_4__0 )? )
            // InternalDomainmodel.g:1276:2: ( rule__CreateDrone__Group_4__0 )?
            {
             before(grammarAccess.getCreateDroneAccess().getGroup_4()); 
            // InternalDomainmodel.g:1277:2: ( rule__CreateDrone__Group_4__0 )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==20) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalDomainmodel.g:1277:3: rule__CreateDrone__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateDrone__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCreateDroneAccess().getGroup_4()); 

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
    // InternalDomainmodel.g:1285:1: rule__CreateDrone__Group__5 : rule__CreateDrone__Group__5__Impl rule__CreateDrone__Group__6 ;
    public final void rule__CreateDrone__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1289:1: ( rule__CreateDrone__Group__5__Impl rule__CreateDrone__Group__6 )
            // InternalDomainmodel.g:1290:2: rule__CreateDrone__Group__5__Impl rule__CreateDrone__Group__6
            {
            pushFollow(FOLLOW_10);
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
    // InternalDomainmodel.g:1297:1: rule__CreateDrone__Group__5__Impl : ( ( rule__CreateDrone__Group_5__0 )? ) ;
    public final void rule__CreateDrone__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1301:1: ( ( ( rule__CreateDrone__Group_5__0 )? ) )
            // InternalDomainmodel.g:1302:1: ( ( rule__CreateDrone__Group_5__0 )? )
            {
            // InternalDomainmodel.g:1302:1: ( ( rule__CreateDrone__Group_5__0 )? )
            // InternalDomainmodel.g:1303:2: ( rule__CreateDrone__Group_5__0 )?
            {
             before(grammarAccess.getCreateDroneAccess().getGroup_5()); 
            // InternalDomainmodel.g:1304:2: ( rule__CreateDrone__Group_5__0 )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==23) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalDomainmodel.g:1304:3: rule__CreateDrone__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateDrone__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCreateDroneAccess().getGroup_5()); 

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
    // InternalDomainmodel.g:1312:1: rule__CreateDrone__Group__6 : rule__CreateDrone__Group__6__Impl rule__CreateDrone__Group__7 ;
    public final void rule__CreateDrone__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1316:1: ( rule__CreateDrone__Group__6__Impl rule__CreateDrone__Group__7 )
            // InternalDomainmodel.g:1317:2: rule__CreateDrone__Group__6__Impl rule__CreateDrone__Group__7
            {
            pushFollow(FOLLOW_10);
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
    // InternalDomainmodel.g:1324:1: rule__CreateDrone__Group__6__Impl : ( ( rule__CreateDrone__Group_6__0 )? ) ;
    public final void rule__CreateDrone__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1328:1: ( ( ( rule__CreateDrone__Group_6__0 )? ) )
            // InternalDomainmodel.g:1329:1: ( ( rule__CreateDrone__Group_6__0 )? )
            {
            // InternalDomainmodel.g:1329:1: ( ( rule__CreateDrone__Group_6__0 )? )
            // InternalDomainmodel.g:1330:2: ( rule__CreateDrone__Group_6__0 )?
            {
             before(grammarAccess.getCreateDroneAccess().getGroup_6()); 
            // InternalDomainmodel.g:1331:2: ( rule__CreateDrone__Group_6__0 )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==24) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalDomainmodel.g:1331:3: rule__CreateDrone__Group_6__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateDrone__Group_6__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCreateDroneAccess().getGroup_6()); 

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
    // InternalDomainmodel.g:1339:1: rule__CreateDrone__Group__7 : rule__CreateDrone__Group__7__Impl rule__CreateDrone__Group__8 ;
    public final void rule__CreateDrone__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1343:1: ( rule__CreateDrone__Group__7__Impl rule__CreateDrone__Group__8 )
            // InternalDomainmodel.g:1344:2: rule__CreateDrone__Group__7__Impl rule__CreateDrone__Group__8
            {
            pushFollow(FOLLOW_10);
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
    // InternalDomainmodel.g:1351:1: rule__CreateDrone__Group__7__Impl : ( ( rule__CreateDrone__Group_7__0 )? ) ;
    public final void rule__CreateDrone__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1355:1: ( ( ( rule__CreateDrone__Group_7__0 )? ) )
            // InternalDomainmodel.g:1356:1: ( ( rule__CreateDrone__Group_7__0 )? )
            {
            // InternalDomainmodel.g:1356:1: ( ( rule__CreateDrone__Group_7__0 )? )
            // InternalDomainmodel.g:1357:2: ( rule__CreateDrone__Group_7__0 )?
            {
             before(grammarAccess.getCreateDroneAccess().getGroup_7()); 
            // InternalDomainmodel.g:1358:2: ( rule__CreateDrone__Group_7__0 )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==25) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalDomainmodel.g:1358:3: rule__CreateDrone__Group_7__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateDrone__Group_7__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCreateDroneAccess().getGroup_7()); 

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
    // InternalDomainmodel.g:1366:1: rule__CreateDrone__Group__8 : rule__CreateDrone__Group__8__Impl rule__CreateDrone__Group__9 ;
    public final void rule__CreateDrone__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1370:1: ( rule__CreateDrone__Group__8__Impl rule__CreateDrone__Group__9 )
            // InternalDomainmodel.g:1371:2: rule__CreateDrone__Group__8__Impl rule__CreateDrone__Group__9
            {
            pushFollow(FOLLOW_10);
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
    // InternalDomainmodel.g:1378:1: rule__CreateDrone__Group__8__Impl : ( ( rule__CreateDrone__Group_8__0 )? ) ;
    public final void rule__CreateDrone__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1382:1: ( ( ( rule__CreateDrone__Group_8__0 )? ) )
            // InternalDomainmodel.g:1383:1: ( ( rule__CreateDrone__Group_8__0 )? )
            {
            // InternalDomainmodel.g:1383:1: ( ( rule__CreateDrone__Group_8__0 )? )
            // InternalDomainmodel.g:1384:2: ( rule__CreateDrone__Group_8__0 )?
            {
             before(grammarAccess.getCreateDroneAccess().getGroup_8()); 
            // InternalDomainmodel.g:1385:2: ( rule__CreateDrone__Group_8__0 )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==26) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalDomainmodel.g:1385:3: rule__CreateDrone__Group_8__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateDrone__Group_8__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCreateDroneAccess().getGroup_8()); 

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
    // InternalDomainmodel.g:1393:1: rule__CreateDrone__Group__9 : rule__CreateDrone__Group__9__Impl rule__CreateDrone__Group__10 ;
    public final void rule__CreateDrone__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1397:1: ( rule__CreateDrone__Group__9__Impl rule__CreateDrone__Group__10 )
            // InternalDomainmodel.g:1398:2: rule__CreateDrone__Group__9__Impl rule__CreateDrone__Group__10
            {
            pushFollow(FOLLOW_10);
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
    // InternalDomainmodel.g:1405:1: rule__CreateDrone__Group__9__Impl : ( ( rule__CreateDrone__Group_9__0 )? ) ;
    public final void rule__CreateDrone__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1409:1: ( ( ( rule__CreateDrone__Group_9__0 )? ) )
            // InternalDomainmodel.g:1410:1: ( ( rule__CreateDrone__Group_9__0 )? )
            {
            // InternalDomainmodel.g:1410:1: ( ( rule__CreateDrone__Group_9__0 )? )
            // InternalDomainmodel.g:1411:2: ( rule__CreateDrone__Group_9__0 )?
            {
             before(grammarAccess.getCreateDroneAccess().getGroup_9()); 
            // InternalDomainmodel.g:1412:2: ( rule__CreateDrone__Group_9__0 )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==27) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalDomainmodel.g:1412:3: rule__CreateDrone__Group_9__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__CreateDrone__Group_9__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCreateDroneAccess().getGroup_9()); 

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
    // InternalDomainmodel.g:1420:1: rule__CreateDrone__Group__10 : rule__CreateDrone__Group__10__Impl ;
    public final void rule__CreateDrone__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1424:1: ( rule__CreateDrone__Group__10__Impl )
            // InternalDomainmodel.g:1425:2: rule__CreateDrone__Group__10__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group__10__Impl();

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
    // InternalDomainmodel.g:1431:1: rule__CreateDrone__Group__10__Impl : ( ')' ) ;
    public final void rule__CreateDrone__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1435:1: ( ( ')' ) )
            // InternalDomainmodel.g:1436:1: ( ')' )
            {
            // InternalDomainmodel.g:1436:1: ( ')' )
            // InternalDomainmodel.g:1437:2: ')'
            {
             before(grammarAccess.getCreateDroneAccess().getRightParenthesisKeyword_10()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getRightParenthesisKeyword_10()); 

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


    // $ANTLR start "rule__CreateDrone__Group_3__0"
    // InternalDomainmodel.g:1447:1: rule__CreateDrone__Group_3__0 : rule__CreateDrone__Group_3__0__Impl rule__CreateDrone__Group_3__1 ;
    public final void rule__CreateDrone__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1451:1: ( rule__CreateDrone__Group_3__0__Impl rule__CreateDrone__Group_3__1 )
            // InternalDomainmodel.g:1452:2: rule__CreateDrone__Group_3__0__Impl rule__CreateDrone__Group_3__1
            {
            pushFollow(FOLLOW_11);
            rule__CreateDrone__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_3__1();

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
    // $ANTLR end "rule__CreateDrone__Group_3__0"


    // $ANTLR start "rule__CreateDrone__Group_3__0__Impl"
    // InternalDomainmodel.g:1459:1: rule__CreateDrone__Group_3__0__Impl : ( 'name =' ) ;
    public final void rule__CreateDrone__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1463:1: ( ( 'name =' ) )
            // InternalDomainmodel.g:1464:1: ( 'name =' )
            {
            // InternalDomainmodel.g:1464:1: ( 'name =' )
            // InternalDomainmodel.g:1465:2: 'name ='
            {
             before(grammarAccess.getCreateDroneAccess().getNameKeyword_3_0()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getNameKeyword_3_0()); 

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
    // $ANTLR end "rule__CreateDrone__Group_3__0__Impl"


    // $ANTLR start "rule__CreateDrone__Group_3__1"
    // InternalDomainmodel.g:1474:1: rule__CreateDrone__Group_3__1 : rule__CreateDrone__Group_3__1__Impl ;
    public final void rule__CreateDrone__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1478:1: ( rule__CreateDrone__Group_3__1__Impl )
            // InternalDomainmodel.g:1479:2: rule__CreateDrone__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_3__1__Impl();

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
    // $ANTLR end "rule__CreateDrone__Group_3__1"


    // $ANTLR start "rule__CreateDrone__Group_3__1__Impl"
    // InternalDomainmodel.g:1485:1: rule__CreateDrone__Group_3__1__Impl : ( ( rule__CreateDrone__DroneNameAssignment_3_1 ) ) ;
    public final void rule__CreateDrone__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1489:1: ( ( ( rule__CreateDrone__DroneNameAssignment_3_1 ) ) )
            // InternalDomainmodel.g:1490:1: ( ( rule__CreateDrone__DroneNameAssignment_3_1 ) )
            {
            // InternalDomainmodel.g:1490:1: ( ( rule__CreateDrone__DroneNameAssignment_3_1 ) )
            // InternalDomainmodel.g:1491:2: ( rule__CreateDrone__DroneNameAssignment_3_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getDroneNameAssignment_3_1()); 
            // InternalDomainmodel.g:1492:2: ( rule__CreateDrone__DroneNameAssignment_3_1 )
            // InternalDomainmodel.g:1492:3: rule__CreateDrone__DroneNameAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__DroneNameAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getDroneNameAssignment_3_1()); 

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
    // $ANTLR end "rule__CreateDrone__Group_3__1__Impl"


    // $ANTLR start "rule__CreateDrone__Group_4__0"
    // InternalDomainmodel.g:1501:1: rule__CreateDrone__Group_4__0 : rule__CreateDrone__Group_4__0__Impl rule__CreateDrone__Group_4__1 ;
    public final void rule__CreateDrone__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1505:1: ( rule__CreateDrone__Group_4__0__Impl rule__CreateDrone__Group_4__1 )
            // InternalDomainmodel.g:1506:2: rule__CreateDrone__Group_4__0__Impl rule__CreateDrone__Group_4__1
            {
            pushFollow(FOLLOW_4);
            rule__CreateDrone__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_4__1();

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
    // $ANTLR end "rule__CreateDrone__Group_4__0"


    // $ANTLR start "rule__CreateDrone__Group_4__0__Impl"
    // InternalDomainmodel.g:1513:1: rule__CreateDrone__Group_4__0__Impl : ( 'mass =' ) ;
    public final void rule__CreateDrone__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1517:1: ( ( 'mass =' ) )
            // InternalDomainmodel.g:1518:1: ( 'mass =' )
            {
            // InternalDomainmodel.g:1518:1: ( 'mass =' )
            // InternalDomainmodel.g:1519:2: 'mass ='
            {
             before(grammarAccess.getCreateDroneAccess().getMassKeyword_4_0()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getMassKeyword_4_0()); 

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
    // $ANTLR end "rule__CreateDrone__Group_4__0__Impl"


    // $ANTLR start "rule__CreateDrone__Group_4__1"
    // InternalDomainmodel.g:1528:1: rule__CreateDrone__Group_4__1 : rule__CreateDrone__Group_4__1__Impl ;
    public final void rule__CreateDrone__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1532:1: ( rule__CreateDrone__Group_4__1__Impl )
            // InternalDomainmodel.g:1533:2: rule__CreateDrone__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_4__1__Impl();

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
    // $ANTLR end "rule__CreateDrone__Group_4__1"


    // $ANTLR start "rule__CreateDrone__Group_4__1__Impl"
    // InternalDomainmodel.g:1539:1: rule__CreateDrone__Group_4__1__Impl : ( ( rule__CreateDrone__MassAssignment_4_1 ) ) ;
    public final void rule__CreateDrone__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1543:1: ( ( ( rule__CreateDrone__MassAssignment_4_1 ) ) )
            // InternalDomainmodel.g:1544:1: ( ( rule__CreateDrone__MassAssignment_4_1 ) )
            {
            // InternalDomainmodel.g:1544:1: ( ( rule__CreateDrone__MassAssignment_4_1 ) )
            // InternalDomainmodel.g:1545:2: ( rule__CreateDrone__MassAssignment_4_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getMassAssignment_4_1()); 
            // InternalDomainmodel.g:1546:2: ( rule__CreateDrone__MassAssignment_4_1 )
            // InternalDomainmodel.g:1546:3: rule__CreateDrone__MassAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__MassAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getMassAssignment_4_1()); 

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
    // $ANTLR end "rule__CreateDrone__Group_4__1__Impl"


    // $ANTLR start "rule__CreateDrone__Group_5__0"
    // InternalDomainmodel.g:1555:1: rule__CreateDrone__Group_5__0 : rule__CreateDrone__Group_5__0__Impl rule__CreateDrone__Group_5__1 ;
    public final void rule__CreateDrone__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1559:1: ( rule__CreateDrone__Group_5__0__Impl rule__CreateDrone__Group_5__1 )
            // InternalDomainmodel.g:1560:2: rule__CreateDrone__Group_5__0__Impl rule__CreateDrone__Group_5__1
            {
            pushFollow(FOLLOW_4);
            rule__CreateDrone__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_5__1();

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
    // $ANTLR end "rule__CreateDrone__Group_5__0"


    // $ANTLR start "rule__CreateDrone__Group_5__0__Impl"
    // InternalDomainmodel.g:1567:1: rule__CreateDrone__Group_5__0__Impl : ( 'speed =' ) ;
    public final void rule__CreateDrone__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1571:1: ( ( 'speed =' ) )
            // InternalDomainmodel.g:1572:1: ( 'speed =' )
            {
            // InternalDomainmodel.g:1572:1: ( 'speed =' )
            // InternalDomainmodel.g:1573:2: 'speed ='
            {
             before(grammarAccess.getCreateDroneAccess().getSpeedKeyword_5_0()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getSpeedKeyword_5_0()); 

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
    // $ANTLR end "rule__CreateDrone__Group_5__0__Impl"


    // $ANTLR start "rule__CreateDrone__Group_5__1"
    // InternalDomainmodel.g:1582:1: rule__CreateDrone__Group_5__1 : rule__CreateDrone__Group_5__1__Impl ;
    public final void rule__CreateDrone__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1586:1: ( rule__CreateDrone__Group_5__1__Impl )
            // InternalDomainmodel.g:1587:2: rule__CreateDrone__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_5__1__Impl();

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
    // $ANTLR end "rule__CreateDrone__Group_5__1"


    // $ANTLR start "rule__CreateDrone__Group_5__1__Impl"
    // InternalDomainmodel.g:1593:1: rule__CreateDrone__Group_5__1__Impl : ( ( rule__CreateDrone__SpeedAssignment_5_1 ) ) ;
    public final void rule__CreateDrone__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1597:1: ( ( ( rule__CreateDrone__SpeedAssignment_5_1 ) ) )
            // InternalDomainmodel.g:1598:1: ( ( rule__CreateDrone__SpeedAssignment_5_1 ) )
            {
            // InternalDomainmodel.g:1598:1: ( ( rule__CreateDrone__SpeedAssignment_5_1 ) )
            // InternalDomainmodel.g:1599:2: ( rule__CreateDrone__SpeedAssignment_5_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getSpeedAssignment_5_1()); 
            // InternalDomainmodel.g:1600:2: ( rule__CreateDrone__SpeedAssignment_5_1 )
            // InternalDomainmodel.g:1600:3: rule__CreateDrone__SpeedAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__SpeedAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getSpeedAssignment_5_1()); 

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
    // $ANTLR end "rule__CreateDrone__Group_5__1__Impl"


    // $ANTLR start "rule__CreateDrone__Group_6__0"
    // InternalDomainmodel.g:1609:1: rule__CreateDrone__Group_6__0 : rule__CreateDrone__Group_6__0__Impl rule__CreateDrone__Group_6__1 ;
    public final void rule__CreateDrone__Group_6__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1613:1: ( rule__CreateDrone__Group_6__0__Impl rule__CreateDrone__Group_6__1 )
            // InternalDomainmodel.g:1614:2: rule__CreateDrone__Group_6__0__Impl rule__CreateDrone__Group_6__1
            {
            pushFollow(FOLLOW_4);
            rule__CreateDrone__Group_6__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_6__1();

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
    // $ANTLR end "rule__CreateDrone__Group_6__0"


    // $ANTLR start "rule__CreateDrone__Group_6__0__Impl"
    // InternalDomainmodel.g:1621:1: rule__CreateDrone__Group_6__0__Impl : ( 'energy =' ) ;
    public final void rule__CreateDrone__Group_6__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1625:1: ( ( 'energy =' ) )
            // InternalDomainmodel.g:1626:1: ( 'energy =' )
            {
            // InternalDomainmodel.g:1626:1: ( 'energy =' )
            // InternalDomainmodel.g:1627:2: 'energy ='
            {
             before(grammarAccess.getCreateDroneAccess().getEnergyKeyword_6_0()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getEnergyKeyword_6_0()); 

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
    // $ANTLR end "rule__CreateDrone__Group_6__0__Impl"


    // $ANTLR start "rule__CreateDrone__Group_6__1"
    // InternalDomainmodel.g:1636:1: rule__CreateDrone__Group_6__1 : rule__CreateDrone__Group_6__1__Impl ;
    public final void rule__CreateDrone__Group_6__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1640:1: ( rule__CreateDrone__Group_6__1__Impl )
            // InternalDomainmodel.g:1641:2: rule__CreateDrone__Group_6__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_6__1__Impl();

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
    // $ANTLR end "rule__CreateDrone__Group_6__1"


    // $ANTLR start "rule__CreateDrone__Group_6__1__Impl"
    // InternalDomainmodel.g:1647:1: rule__CreateDrone__Group_6__1__Impl : ( ( rule__CreateDrone__EnergyAssignment_6_1 ) ) ;
    public final void rule__CreateDrone__Group_6__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1651:1: ( ( ( rule__CreateDrone__EnergyAssignment_6_1 ) ) )
            // InternalDomainmodel.g:1652:1: ( ( rule__CreateDrone__EnergyAssignment_6_1 ) )
            {
            // InternalDomainmodel.g:1652:1: ( ( rule__CreateDrone__EnergyAssignment_6_1 ) )
            // InternalDomainmodel.g:1653:2: ( rule__CreateDrone__EnergyAssignment_6_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getEnergyAssignment_6_1()); 
            // InternalDomainmodel.g:1654:2: ( rule__CreateDrone__EnergyAssignment_6_1 )
            // InternalDomainmodel.g:1654:3: rule__CreateDrone__EnergyAssignment_6_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__EnergyAssignment_6_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getEnergyAssignment_6_1()); 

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
    // $ANTLR end "rule__CreateDrone__Group_6__1__Impl"


    // $ANTLR start "rule__CreateDrone__Group_7__0"
    // InternalDomainmodel.g:1663:1: rule__CreateDrone__Group_7__0 : rule__CreateDrone__Group_7__0__Impl rule__CreateDrone__Group_7__1 ;
    public final void rule__CreateDrone__Group_7__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1667:1: ( rule__CreateDrone__Group_7__0__Impl rule__CreateDrone__Group_7__1 )
            // InternalDomainmodel.g:1668:2: rule__CreateDrone__Group_7__0__Impl rule__CreateDrone__Group_7__1
            {
            pushFollow(FOLLOW_7);
            rule__CreateDrone__Group_7__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_7__1();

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
    // $ANTLR end "rule__CreateDrone__Group_7__0"


    // $ANTLR start "rule__CreateDrone__Group_7__0__Impl"
    // InternalDomainmodel.g:1675:1: rule__CreateDrone__Group_7__0__Impl : ( 'start =' ) ;
    public final void rule__CreateDrone__Group_7__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1679:1: ( ( 'start =' ) )
            // InternalDomainmodel.g:1680:1: ( 'start =' )
            {
            // InternalDomainmodel.g:1680:1: ( 'start =' )
            // InternalDomainmodel.g:1681:2: 'start ='
            {
             before(grammarAccess.getCreateDroneAccess().getStartKeyword_7_0()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getStartKeyword_7_0()); 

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
    // $ANTLR end "rule__CreateDrone__Group_7__0__Impl"


    // $ANTLR start "rule__CreateDrone__Group_7__1"
    // InternalDomainmodel.g:1690:1: rule__CreateDrone__Group_7__1 : rule__CreateDrone__Group_7__1__Impl ;
    public final void rule__CreateDrone__Group_7__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1694:1: ( rule__CreateDrone__Group_7__1__Impl )
            // InternalDomainmodel.g:1695:2: rule__CreateDrone__Group_7__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_7__1__Impl();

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
    // $ANTLR end "rule__CreateDrone__Group_7__1"


    // $ANTLR start "rule__CreateDrone__Group_7__1__Impl"
    // InternalDomainmodel.g:1701:1: rule__CreateDrone__Group_7__1__Impl : ( ( rule__CreateDrone__StartAssignment_7_1 ) ) ;
    public final void rule__CreateDrone__Group_7__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1705:1: ( ( ( rule__CreateDrone__StartAssignment_7_1 ) ) )
            // InternalDomainmodel.g:1706:1: ( ( rule__CreateDrone__StartAssignment_7_1 ) )
            {
            // InternalDomainmodel.g:1706:1: ( ( rule__CreateDrone__StartAssignment_7_1 ) )
            // InternalDomainmodel.g:1707:2: ( rule__CreateDrone__StartAssignment_7_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getStartAssignment_7_1()); 
            // InternalDomainmodel.g:1708:2: ( rule__CreateDrone__StartAssignment_7_1 )
            // InternalDomainmodel.g:1708:3: rule__CreateDrone__StartAssignment_7_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__StartAssignment_7_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getStartAssignment_7_1()); 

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
    // $ANTLR end "rule__CreateDrone__Group_7__1__Impl"


    // $ANTLR start "rule__CreateDrone__Group_8__0"
    // InternalDomainmodel.g:1717:1: rule__CreateDrone__Group_8__0 : rule__CreateDrone__Group_8__0__Impl rule__CreateDrone__Group_8__1 ;
    public final void rule__CreateDrone__Group_8__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1721:1: ( rule__CreateDrone__Group_8__0__Impl rule__CreateDrone__Group_8__1 )
            // InternalDomainmodel.g:1722:2: rule__CreateDrone__Group_8__0__Impl rule__CreateDrone__Group_8__1
            {
            pushFollow(FOLLOW_7);
            rule__CreateDrone__Group_8__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_8__1();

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
    // $ANTLR end "rule__CreateDrone__Group_8__0"


    // $ANTLR start "rule__CreateDrone__Group_8__0__Impl"
    // InternalDomainmodel.g:1729:1: rule__CreateDrone__Group_8__0__Impl : ( 'end =' ) ;
    public final void rule__CreateDrone__Group_8__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1733:1: ( ( 'end =' ) )
            // InternalDomainmodel.g:1734:1: ( 'end =' )
            {
            // InternalDomainmodel.g:1734:1: ( 'end =' )
            // InternalDomainmodel.g:1735:2: 'end ='
            {
             before(grammarAccess.getCreateDroneAccess().getEndKeyword_8_0()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getEndKeyword_8_0()); 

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
    // $ANTLR end "rule__CreateDrone__Group_8__0__Impl"


    // $ANTLR start "rule__CreateDrone__Group_8__1"
    // InternalDomainmodel.g:1744:1: rule__CreateDrone__Group_8__1 : rule__CreateDrone__Group_8__1__Impl ;
    public final void rule__CreateDrone__Group_8__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1748:1: ( rule__CreateDrone__Group_8__1__Impl )
            // InternalDomainmodel.g:1749:2: rule__CreateDrone__Group_8__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_8__1__Impl();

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
    // $ANTLR end "rule__CreateDrone__Group_8__1"


    // $ANTLR start "rule__CreateDrone__Group_8__1__Impl"
    // InternalDomainmodel.g:1755:1: rule__CreateDrone__Group_8__1__Impl : ( ( rule__CreateDrone__EndAssignment_8_1 ) ) ;
    public final void rule__CreateDrone__Group_8__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1759:1: ( ( ( rule__CreateDrone__EndAssignment_8_1 ) ) )
            // InternalDomainmodel.g:1760:1: ( ( rule__CreateDrone__EndAssignment_8_1 ) )
            {
            // InternalDomainmodel.g:1760:1: ( ( rule__CreateDrone__EndAssignment_8_1 ) )
            // InternalDomainmodel.g:1761:2: ( rule__CreateDrone__EndAssignment_8_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getEndAssignment_8_1()); 
            // InternalDomainmodel.g:1762:2: ( rule__CreateDrone__EndAssignment_8_1 )
            // InternalDomainmodel.g:1762:3: rule__CreateDrone__EndAssignment_8_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__EndAssignment_8_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getEndAssignment_8_1()); 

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
    // $ANTLR end "rule__CreateDrone__Group_8__1__Impl"


    // $ANTLR start "rule__CreateDrone__Group_9__0"
    // InternalDomainmodel.g:1771:1: rule__CreateDrone__Group_9__0 : rule__CreateDrone__Group_9__0__Impl rule__CreateDrone__Group_9__1 ;
    public final void rule__CreateDrone__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1775:1: ( rule__CreateDrone__Group_9__0__Impl rule__CreateDrone__Group_9__1 )
            // InternalDomainmodel.g:1776:2: rule__CreateDrone__Group_9__0__Impl rule__CreateDrone__Group_9__1
            {
            pushFollow(FOLLOW_6);
            rule__CreateDrone__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_9__1();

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
    // $ANTLR end "rule__CreateDrone__Group_9__0"


    // $ANTLR start "rule__CreateDrone__Group_9__0__Impl"
    // InternalDomainmodel.g:1783:1: rule__CreateDrone__Group_9__0__Impl : ( 'payload =' ) ;
    public final void rule__CreateDrone__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1787:1: ( ( 'payload =' ) )
            // InternalDomainmodel.g:1788:1: ( 'payload =' )
            {
            // InternalDomainmodel.g:1788:1: ( 'payload =' )
            // InternalDomainmodel.g:1789:2: 'payload ='
            {
             before(grammarAccess.getCreateDroneAccess().getPayloadKeyword_9_0()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getPayloadKeyword_9_0()); 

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
    // $ANTLR end "rule__CreateDrone__Group_9__0__Impl"


    // $ANTLR start "rule__CreateDrone__Group_9__1"
    // InternalDomainmodel.g:1798:1: rule__CreateDrone__Group_9__1 : rule__CreateDrone__Group_9__1__Impl ;
    public final void rule__CreateDrone__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1802:1: ( rule__CreateDrone__Group_9__1__Impl )
            // InternalDomainmodel.g:1803:2: rule__CreateDrone__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__Group_9__1__Impl();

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
    // $ANTLR end "rule__CreateDrone__Group_9__1"


    // $ANTLR start "rule__CreateDrone__Group_9__1__Impl"
    // InternalDomainmodel.g:1809:1: rule__CreateDrone__Group_9__1__Impl : ( ( rule__CreateDrone__PayloadAssignment_9_1 ) ) ;
    public final void rule__CreateDrone__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1813:1: ( ( ( rule__CreateDrone__PayloadAssignment_9_1 ) ) )
            // InternalDomainmodel.g:1814:1: ( ( rule__CreateDrone__PayloadAssignment_9_1 ) )
            {
            // InternalDomainmodel.g:1814:1: ( ( rule__CreateDrone__PayloadAssignment_9_1 ) )
            // InternalDomainmodel.g:1815:2: ( rule__CreateDrone__PayloadAssignment_9_1 )
            {
             before(grammarAccess.getCreateDroneAccess().getPayloadAssignment_9_1()); 
            // InternalDomainmodel.g:1816:2: ( rule__CreateDrone__PayloadAssignment_9_1 )
            // InternalDomainmodel.g:1816:3: rule__CreateDrone__PayloadAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateDrone__PayloadAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateDroneAccess().getPayloadAssignment_9_1()); 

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
    // $ANTLR end "rule__CreateDrone__Group_9__1__Impl"


    // $ANTLR start "rule__ConfigCommand__Group__0"
    // InternalDomainmodel.g:1825:1: rule__ConfigCommand__Group__0 : rule__ConfigCommand__Group__0__Impl rule__ConfigCommand__Group__1 ;
    public final void rule__ConfigCommand__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1829:1: ( rule__ConfigCommand__Group__0__Impl rule__ConfigCommand__Group__1 )
            // InternalDomainmodel.g:1830:2: rule__ConfigCommand__Group__0__Impl rule__ConfigCommand__Group__1
            {
            pushFollow(FOLLOW_12);
            rule__ConfigCommand__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConfigCommand__Group__1();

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
    // $ANTLR end "rule__ConfigCommand__Group__0"


    // $ANTLR start "rule__ConfigCommand__Group__0__Impl"
    // InternalDomainmodel.g:1837:1: rule__ConfigCommand__Group__0__Impl : ( 'config' ) ;
    public final void rule__ConfigCommand__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1841:1: ( ( 'config' ) )
            // InternalDomainmodel.g:1842:1: ( 'config' )
            {
            // InternalDomainmodel.g:1842:1: ( 'config' )
            // InternalDomainmodel.g:1843:2: 'config'
            {
             before(grammarAccess.getConfigCommandAccess().getConfigKeyword_0()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getConfigCommandAccess().getConfigKeyword_0()); 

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
    // $ANTLR end "rule__ConfigCommand__Group__0__Impl"


    // $ANTLR start "rule__ConfigCommand__Group__1"
    // InternalDomainmodel.g:1852:1: rule__ConfigCommand__Group__1 : rule__ConfigCommand__Group__1__Impl ;
    public final void rule__ConfigCommand__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1856:1: ( rule__ConfigCommand__Group__1__Impl )
            // InternalDomainmodel.g:1857:2: rule__ConfigCommand__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConfigCommand__Group__1__Impl();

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
    // $ANTLR end "rule__ConfigCommand__Group__1"


    // $ANTLR start "rule__ConfigCommand__Group__1__Impl"
    // InternalDomainmodel.g:1863:1: rule__ConfigCommand__Group__1__Impl : ( ( rule__ConfigCommand__DimensionCommandAssignment_1 ) ) ;
    public final void rule__ConfigCommand__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1867:1: ( ( ( rule__ConfigCommand__DimensionCommandAssignment_1 ) ) )
            // InternalDomainmodel.g:1868:1: ( ( rule__ConfigCommand__DimensionCommandAssignment_1 ) )
            {
            // InternalDomainmodel.g:1868:1: ( ( rule__ConfigCommand__DimensionCommandAssignment_1 ) )
            // InternalDomainmodel.g:1869:2: ( rule__ConfigCommand__DimensionCommandAssignment_1 )
            {
             before(grammarAccess.getConfigCommandAccess().getDimensionCommandAssignment_1()); 
            // InternalDomainmodel.g:1870:2: ( rule__ConfigCommand__DimensionCommandAssignment_1 )
            // InternalDomainmodel.g:1870:3: rule__ConfigCommand__DimensionCommandAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ConfigCommand__DimensionCommandAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getConfigCommandAccess().getDimensionCommandAssignment_1()); 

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
    // $ANTLR end "rule__ConfigCommand__Group__1__Impl"


    // $ANTLR start "rule__DimensionCommand__Group__0"
    // InternalDomainmodel.g:1879:1: rule__DimensionCommand__Group__0 : rule__DimensionCommand__Group__0__Impl rule__DimensionCommand__Group__1 ;
    public final void rule__DimensionCommand__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1883:1: ( rule__DimensionCommand__Group__0__Impl rule__DimensionCommand__Group__1 )
            // InternalDomainmodel.g:1884:2: rule__DimensionCommand__Group__0__Impl rule__DimensionCommand__Group__1
            {
            pushFollow(FOLLOW_13);
            rule__DimensionCommand__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__DimensionCommand__Group__1();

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
    // $ANTLR end "rule__DimensionCommand__Group__0"


    // $ANTLR start "rule__DimensionCommand__Group__0__Impl"
    // InternalDomainmodel.g:1891:1: rule__DimensionCommand__Group__0__Impl : ( 'dimension' ) ;
    public final void rule__DimensionCommand__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1895:1: ( ( 'dimension' ) )
            // InternalDomainmodel.g:1896:1: ( 'dimension' )
            {
            // InternalDomainmodel.g:1896:1: ( 'dimension' )
            // InternalDomainmodel.g:1897:2: 'dimension'
            {
             before(grammarAccess.getDimensionCommandAccess().getDimensionKeyword_0()); 
            match(input,29,FOLLOW_2); 
             after(grammarAccess.getDimensionCommandAccess().getDimensionKeyword_0()); 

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
    // $ANTLR end "rule__DimensionCommand__Group__0__Impl"


    // $ANTLR start "rule__DimensionCommand__Group__1"
    // InternalDomainmodel.g:1906:1: rule__DimensionCommand__Group__1 : rule__DimensionCommand__Group__1__Impl ;
    public final void rule__DimensionCommand__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1910:1: ( rule__DimensionCommand__Group__1__Impl )
            // InternalDomainmodel.g:1911:2: rule__DimensionCommand__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__DimensionCommand__Group__1__Impl();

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
    // $ANTLR end "rule__DimensionCommand__Group__1"


    // $ANTLR start "rule__DimensionCommand__Group__1__Impl"
    // InternalDomainmodel.g:1917:1: rule__DimensionCommand__Group__1__Impl : ( ( rule__DimensionCommand__DimensionAssignment_1 ) ) ;
    public final void rule__DimensionCommand__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1921:1: ( ( ( rule__DimensionCommand__DimensionAssignment_1 ) ) )
            // InternalDomainmodel.g:1922:1: ( ( rule__DimensionCommand__DimensionAssignment_1 ) )
            {
            // InternalDomainmodel.g:1922:1: ( ( rule__DimensionCommand__DimensionAssignment_1 ) )
            // InternalDomainmodel.g:1923:2: ( rule__DimensionCommand__DimensionAssignment_1 )
            {
             before(grammarAccess.getDimensionCommandAccess().getDimensionAssignment_1()); 
            // InternalDomainmodel.g:1924:2: ( rule__DimensionCommand__DimensionAssignment_1 )
            // InternalDomainmodel.g:1924:3: rule__DimensionCommand__DimensionAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__DimensionCommand__DimensionAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getDimensionCommandAccess().getDimensionAssignment_1()); 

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
    // $ANTLR end "rule__DimensionCommand__Group__1__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_0__0"
    // InternalDomainmodel.g:1933:1: rule__CreateObstacle__Group_0__0 : rule__CreateObstacle__Group_0__0__Impl rule__CreateObstacle__Group_0__1 ;
    public final void rule__CreateObstacle__Group_0__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1937:1: ( rule__CreateObstacle__Group_0__0__Impl rule__CreateObstacle__Group_0__1 )
            // InternalDomainmodel.g:1938:2: rule__CreateObstacle__Group_0__0__Impl rule__CreateObstacle__Group_0__1
            {
            pushFollow(FOLLOW_6);
            rule__CreateObstacle__Group_0__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_0__1();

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
    // $ANTLR end "rule__CreateObstacle__Group_0__0"


    // $ANTLR start "rule__CreateObstacle__Group_0__0__Impl"
    // InternalDomainmodel.g:1945:1: rule__CreateObstacle__Group_0__0__Impl : ( 'create obstacle' ) ;
    public final void rule__CreateObstacle__Group_0__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1949:1: ( ( 'create obstacle' ) )
            // InternalDomainmodel.g:1950:1: ( 'create obstacle' )
            {
            // InternalDomainmodel.g:1950:1: ( 'create obstacle' )
            // InternalDomainmodel.g:1951:2: 'create obstacle'
            {
             before(grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_0_0()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_0_0()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_0__0__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_0__1"
    // InternalDomainmodel.g:1960:1: rule__CreateObstacle__Group_0__1 : rule__CreateObstacle__Group_0__1__Impl rule__CreateObstacle__Group_0__2 ;
    public final void rule__CreateObstacle__Group_0__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1964:1: ( rule__CreateObstacle__Group_0__1__Impl rule__CreateObstacle__Group_0__2 )
            // InternalDomainmodel.g:1965:2: rule__CreateObstacle__Group_0__1__Impl rule__CreateObstacle__Group_0__2
            {
            pushFollow(FOLLOW_7);
            rule__CreateObstacle__Group_0__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_0__2();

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
    // $ANTLR end "rule__CreateObstacle__Group_0__1"


    // $ANTLR start "rule__CreateObstacle__Group_0__1__Impl"
    // InternalDomainmodel.g:1972:1: rule__CreateObstacle__Group_0__1__Impl : ( ( rule__CreateObstacle__NameAssignment_0_1 ) ) ;
    public final void rule__CreateObstacle__Group_0__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1976:1: ( ( ( rule__CreateObstacle__NameAssignment_0_1 ) ) )
            // InternalDomainmodel.g:1977:1: ( ( rule__CreateObstacle__NameAssignment_0_1 ) )
            {
            // InternalDomainmodel.g:1977:1: ( ( rule__CreateObstacle__NameAssignment_0_1 ) )
            // InternalDomainmodel.g:1978:2: ( rule__CreateObstacle__NameAssignment_0_1 )
            {
             before(grammarAccess.getCreateObstacleAccess().getNameAssignment_0_1()); 
            // InternalDomainmodel.g:1979:2: ( rule__CreateObstacle__NameAssignment_0_1 )
            // InternalDomainmodel.g:1979:3: rule__CreateObstacle__NameAssignment_0_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacle__NameAssignment_0_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateObstacleAccess().getNameAssignment_0_1()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_0__1__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_0__2"
    // InternalDomainmodel.g:1987:1: rule__CreateObstacle__Group_0__2 : rule__CreateObstacle__Group_0__2__Impl rule__CreateObstacle__Group_0__3 ;
    public final void rule__CreateObstacle__Group_0__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:1991:1: ( rule__CreateObstacle__Group_0__2__Impl rule__CreateObstacle__Group_0__3 )
            // InternalDomainmodel.g:1992:2: rule__CreateObstacle__Group_0__2__Impl rule__CreateObstacle__Group_0__3
            {
            pushFollow(FOLLOW_7);
            rule__CreateObstacle__Group_0__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_0__3();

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
    // $ANTLR end "rule__CreateObstacle__Group_0__2"


    // $ANTLR start "rule__CreateObstacle__Group_0__2__Impl"
    // InternalDomainmodel.g:1999:1: rule__CreateObstacle__Group_0__2__Impl : ( '(' ) ;
    public final void rule__CreateObstacle__Group_0__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2003:1: ( ( '(' ) )
            // InternalDomainmodel.g:2004:1: ( '(' )
            {
            // InternalDomainmodel.g:2004:1: ( '(' )
            // InternalDomainmodel.g:2005:2: '('
            {
             before(grammarAccess.getCreateObstacleAccess().getLeftParenthesisKeyword_0_2()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getCreateObstacleAccess().getLeftParenthesisKeyword_0_2()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_0__2__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_0__3"
    // InternalDomainmodel.g:2014:1: rule__CreateObstacle__Group_0__3 : rule__CreateObstacle__Group_0__3__Impl rule__CreateObstacle__Group_0__4 ;
    public final void rule__CreateObstacle__Group_0__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2018:1: ( rule__CreateObstacle__Group_0__3__Impl rule__CreateObstacle__Group_0__4 )
            // InternalDomainmodel.g:2019:2: rule__CreateObstacle__Group_0__3__Impl rule__CreateObstacle__Group_0__4
            {
            pushFollow(FOLLOW_5);
            rule__CreateObstacle__Group_0__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_0__4();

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
    // $ANTLR end "rule__CreateObstacle__Group_0__3"


    // $ANTLR start "rule__CreateObstacle__Group_0__3__Impl"
    // InternalDomainmodel.g:2026:1: rule__CreateObstacle__Group_0__3__Impl : ( ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 ) ) ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 )* ) ) ;
    public final void rule__CreateObstacle__Group_0__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2030:1: ( ( ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 ) ) ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 )* ) ) )
            // InternalDomainmodel.g:2031:1: ( ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 ) ) ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 )* ) )
            {
            // InternalDomainmodel.g:2031:1: ( ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 ) ) ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 )* ) )
            // InternalDomainmodel.g:2032:2: ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 ) ) ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 )* )
            {
            // InternalDomainmodel.g:2032:2: ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 ) )
            // InternalDomainmodel.g:2033:3: ( rule__CreateObstacle__CoordinatesAssignment_0_3 )
            {
             before(grammarAccess.getCreateObstacleAccess().getCoordinatesAssignment_0_3()); 
            // InternalDomainmodel.g:2034:3: ( rule__CreateObstacle__CoordinatesAssignment_0_3 )
            // InternalDomainmodel.g:2034:4: rule__CreateObstacle__CoordinatesAssignment_0_3
            {
            pushFollow(FOLLOW_14);
            rule__CreateObstacle__CoordinatesAssignment_0_3();

            state._fsp--;


            }

             after(grammarAccess.getCreateObstacleAccess().getCoordinatesAssignment_0_3()); 

            }

            // InternalDomainmodel.g:2037:2: ( ( rule__CreateObstacle__CoordinatesAssignment_0_3 )* )
            // InternalDomainmodel.g:2038:3: ( rule__CreateObstacle__CoordinatesAssignment_0_3 )*
            {
             before(grammarAccess.getCreateObstacleAccess().getCoordinatesAssignment_0_3()); 
            // InternalDomainmodel.g:2039:3: ( rule__CreateObstacle__CoordinatesAssignment_0_3 )*
            loop15:
            do {
                int alt15=2;
                int LA15_0 = input.LA(1);

                if ( (LA15_0==15) ) {
                    alt15=1;
                }


                switch (alt15) {
            	case 1 :
            	    // InternalDomainmodel.g:2039:4: rule__CreateObstacle__CoordinatesAssignment_0_3
            	    {
            	    pushFollow(FOLLOW_14);
            	    rule__CreateObstacle__CoordinatesAssignment_0_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop15;
                }
            } while (true);

             after(grammarAccess.getCreateObstacleAccess().getCoordinatesAssignment_0_3()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_0__3__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_0__4"
    // InternalDomainmodel.g:2048:1: rule__CreateObstacle__Group_0__4 : rule__CreateObstacle__Group_0__4__Impl ;
    public final void rule__CreateObstacle__Group_0__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2052:1: ( rule__CreateObstacle__Group_0__4__Impl )
            // InternalDomainmodel.g:2053:2: rule__CreateObstacle__Group_0__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_0__4__Impl();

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
    // $ANTLR end "rule__CreateObstacle__Group_0__4"


    // $ANTLR start "rule__CreateObstacle__Group_0__4__Impl"
    // InternalDomainmodel.g:2059:1: rule__CreateObstacle__Group_0__4__Impl : ( ')' ) ;
    public final void rule__CreateObstacle__Group_0__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2063:1: ( ( ')' ) )
            // InternalDomainmodel.g:2064:1: ( ')' )
            {
            // InternalDomainmodel.g:2064:1: ( ')' )
            // InternalDomainmodel.g:2065:2: ')'
            {
             before(grammarAccess.getCreateObstacleAccess().getRightParenthesisKeyword_0_4()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCreateObstacleAccess().getRightParenthesisKeyword_0_4()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_0__4__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_1__0"
    // InternalDomainmodel.g:2075:1: rule__CreateObstacle__Group_1__0 : rule__CreateObstacle__Group_1__0__Impl rule__CreateObstacle__Group_1__1 ;
    public final void rule__CreateObstacle__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2079:1: ( rule__CreateObstacle__Group_1__0__Impl rule__CreateObstacle__Group_1__1 )
            // InternalDomainmodel.g:2080:2: rule__CreateObstacle__Group_1__0__Impl rule__CreateObstacle__Group_1__1
            {
            pushFollow(FOLLOW_6);
            rule__CreateObstacle__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_1__1();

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
    // $ANTLR end "rule__CreateObstacle__Group_1__0"


    // $ANTLR start "rule__CreateObstacle__Group_1__0__Impl"
    // InternalDomainmodel.g:2087:1: rule__CreateObstacle__Group_1__0__Impl : ( 'create obstacle' ) ;
    public final void rule__CreateObstacle__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2091:1: ( ( 'create obstacle' ) )
            // InternalDomainmodel.g:2092:1: ( 'create obstacle' )
            {
            // InternalDomainmodel.g:2092:1: ( 'create obstacle' )
            // InternalDomainmodel.g:2093:2: 'create obstacle'
            {
             before(grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_1_0()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getCreateObstacleAccess().getCreateObstacleKeyword_1_0()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_1__0__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_1__1"
    // InternalDomainmodel.g:2102:1: rule__CreateObstacle__Group_1__1 : rule__CreateObstacle__Group_1__1__Impl rule__CreateObstacle__Group_1__2 ;
    public final void rule__CreateObstacle__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2106:1: ( rule__CreateObstacle__Group_1__1__Impl rule__CreateObstacle__Group_1__2 )
            // InternalDomainmodel.g:2107:2: rule__CreateObstacle__Group_1__1__Impl rule__CreateObstacle__Group_1__2
            {
            pushFollow(FOLLOW_15);
            rule__CreateObstacle__Group_1__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_1__2();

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
    // $ANTLR end "rule__CreateObstacle__Group_1__1"


    // $ANTLR start "rule__CreateObstacle__Group_1__1__Impl"
    // InternalDomainmodel.g:2114:1: rule__CreateObstacle__Group_1__1__Impl : ( ( rule__CreateObstacle__NameAssignment_1_1 ) ) ;
    public final void rule__CreateObstacle__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2118:1: ( ( ( rule__CreateObstacle__NameAssignment_1_1 ) ) )
            // InternalDomainmodel.g:2119:1: ( ( rule__CreateObstacle__NameAssignment_1_1 ) )
            {
            // InternalDomainmodel.g:2119:1: ( ( rule__CreateObstacle__NameAssignment_1_1 ) )
            // InternalDomainmodel.g:2120:2: ( rule__CreateObstacle__NameAssignment_1_1 )
            {
             before(grammarAccess.getCreateObstacleAccess().getNameAssignment_1_1()); 
            // InternalDomainmodel.g:2121:2: ( rule__CreateObstacle__NameAssignment_1_1 )
            // InternalDomainmodel.g:2121:3: rule__CreateObstacle__NameAssignment_1_1
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacle__NameAssignment_1_1();

            state._fsp--;


            }

             after(grammarAccess.getCreateObstacleAccess().getNameAssignment_1_1()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_1__1__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_1__2"
    // InternalDomainmodel.g:2129:1: rule__CreateObstacle__Group_1__2 : rule__CreateObstacle__Group_1__2__Impl rule__CreateObstacle__Group_1__3 ;
    public final void rule__CreateObstacle__Group_1__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2133:1: ( rule__CreateObstacle__Group_1__2__Impl rule__CreateObstacle__Group_1__3 )
            // InternalDomainmodel.g:2134:2: rule__CreateObstacle__Group_1__2__Impl rule__CreateObstacle__Group_1__3
            {
            pushFollow(FOLLOW_11);
            rule__CreateObstacle__Group_1__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_1__3();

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
    // $ANTLR end "rule__CreateObstacle__Group_1__2"


    // $ANTLR start "rule__CreateObstacle__Group_1__2__Impl"
    // InternalDomainmodel.g:2141:1: rule__CreateObstacle__Group_1__2__Impl : ( 'from' ) ;
    public final void rule__CreateObstacle__Group_1__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2145:1: ( ( 'from' ) )
            // InternalDomainmodel.g:2146:1: ( 'from' )
            {
            // InternalDomainmodel.g:2146:1: ( 'from' )
            // InternalDomainmodel.g:2147:2: 'from'
            {
             before(grammarAccess.getCreateObstacleAccess().getFromKeyword_1_2()); 
            match(input,31,FOLLOW_2); 
             after(grammarAccess.getCreateObstacleAccess().getFromKeyword_1_2()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_1__2__Impl"


    // $ANTLR start "rule__CreateObstacle__Group_1__3"
    // InternalDomainmodel.g:2156:1: rule__CreateObstacle__Group_1__3 : rule__CreateObstacle__Group_1__3__Impl ;
    public final void rule__CreateObstacle__Group_1__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2160:1: ( rule__CreateObstacle__Group_1__3__Impl )
            // InternalDomainmodel.g:2161:2: rule__CreateObstacle__Group_1__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacle__Group_1__3__Impl();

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
    // $ANTLR end "rule__CreateObstacle__Group_1__3"


    // $ANTLR start "rule__CreateObstacle__Group_1__3__Impl"
    // InternalDomainmodel.g:2167:1: rule__CreateObstacle__Group_1__3__Impl : ( ( rule__CreateObstacle__PathAssignment_1_3 ) ) ;
    public final void rule__CreateObstacle__Group_1__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2171:1: ( ( ( rule__CreateObstacle__PathAssignment_1_3 ) ) )
            // InternalDomainmodel.g:2172:1: ( ( rule__CreateObstacle__PathAssignment_1_3 ) )
            {
            // InternalDomainmodel.g:2172:1: ( ( rule__CreateObstacle__PathAssignment_1_3 ) )
            // InternalDomainmodel.g:2173:2: ( rule__CreateObstacle__PathAssignment_1_3 )
            {
             before(grammarAccess.getCreateObstacleAccess().getPathAssignment_1_3()); 
            // InternalDomainmodel.g:2174:2: ( rule__CreateObstacle__PathAssignment_1_3 )
            // InternalDomainmodel.g:2174:3: rule__CreateObstacle__PathAssignment_1_3
            {
            pushFollow(FOLLOW_2);
            rule__CreateObstacle__PathAssignment_1_3();

            state._fsp--;


            }

             after(grammarAccess.getCreateObstacleAccess().getPathAssignment_1_3()); 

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
    // $ANTLR end "rule__CreateObstacle__Group_1__3__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group__0"
    // InternalDomainmodel.g:2183:1: rule__BuildEnvironment__Group__0 : rule__BuildEnvironment__Group__0__Impl rule__BuildEnvironment__Group__1 ;
    public final void rule__BuildEnvironment__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2187:1: ( rule__BuildEnvironment__Group__0__Impl rule__BuildEnvironment__Group__1 )
            // InternalDomainmodel.g:2188:2: rule__BuildEnvironment__Group__0__Impl rule__BuildEnvironment__Group__1
            {
            pushFollow(FOLLOW_7);
            rule__BuildEnvironment__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group__1();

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
    // $ANTLR end "rule__BuildEnvironment__Group__0"


    // $ANTLR start "rule__BuildEnvironment__Group__0__Impl"
    // InternalDomainmodel.g:2195:1: rule__BuildEnvironment__Group__0__Impl : ( 'run environment' ) ;
    public final void rule__BuildEnvironment__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2199:1: ( ( 'run environment' ) )
            // InternalDomainmodel.g:2200:1: ( 'run environment' )
            {
            // InternalDomainmodel.g:2200:1: ( 'run environment' )
            // InternalDomainmodel.g:2201:2: 'run environment'
            {
             before(grammarAccess.getBuildEnvironmentAccess().getRunEnvironmentKeyword_0()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getRunEnvironmentKeyword_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group__0__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group__1"
    // InternalDomainmodel.g:2210:1: rule__BuildEnvironment__Group__1 : rule__BuildEnvironment__Group__1__Impl rule__BuildEnvironment__Group__2 ;
    public final void rule__BuildEnvironment__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2214:1: ( rule__BuildEnvironment__Group__1__Impl rule__BuildEnvironment__Group__2 )
            // InternalDomainmodel.g:2215:2: rule__BuildEnvironment__Group__1__Impl rule__BuildEnvironment__Group__2
            {
            pushFollow(FOLLOW_16);
            rule__BuildEnvironment__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group__2();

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
    // $ANTLR end "rule__BuildEnvironment__Group__1"


    // $ANTLR start "rule__BuildEnvironment__Group__1__Impl"
    // InternalDomainmodel.g:2222:1: rule__BuildEnvironment__Group__1__Impl : ( '(' ) ;
    public final void rule__BuildEnvironment__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2226:1: ( ( '(' ) )
            // InternalDomainmodel.g:2227:1: ( '(' )
            {
            // InternalDomainmodel.g:2227:1: ( '(' )
            // InternalDomainmodel.g:2228:2: '('
            {
             before(grammarAccess.getBuildEnvironmentAccess().getLeftParenthesisKeyword_1()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getLeftParenthesisKeyword_1()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group__1__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group__2"
    // InternalDomainmodel.g:2237:1: rule__BuildEnvironment__Group__2 : rule__BuildEnvironment__Group__2__Impl rule__BuildEnvironment__Group__3 ;
    public final void rule__BuildEnvironment__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2241:1: ( rule__BuildEnvironment__Group__2__Impl rule__BuildEnvironment__Group__3 )
            // InternalDomainmodel.g:2242:2: rule__BuildEnvironment__Group__2__Impl rule__BuildEnvironment__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__BuildEnvironment__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group__3();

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
    // $ANTLR end "rule__BuildEnvironment__Group__2"


    // $ANTLR start "rule__BuildEnvironment__Group__2__Impl"
    // InternalDomainmodel.g:2249:1: rule__BuildEnvironment__Group__2__Impl : ( ( rule__BuildEnvironment__UnorderedGroup_2 ) ) ;
    public final void rule__BuildEnvironment__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2253:1: ( ( ( rule__BuildEnvironment__UnorderedGroup_2 ) ) )
            // InternalDomainmodel.g:2254:1: ( ( rule__BuildEnvironment__UnorderedGroup_2 ) )
            {
            // InternalDomainmodel.g:2254:1: ( ( rule__BuildEnvironment__UnorderedGroup_2 ) )
            // InternalDomainmodel.g:2255:2: ( rule__BuildEnvironment__UnorderedGroup_2 )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2()); 
            // InternalDomainmodel.g:2256:2: ( rule__BuildEnvironment__UnorderedGroup_2 )
            // InternalDomainmodel.g:2256:3: rule__BuildEnvironment__UnorderedGroup_2
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__UnorderedGroup_2();

            state._fsp--;


            }

             after(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group__2__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group__3"
    // InternalDomainmodel.g:2264:1: rule__BuildEnvironment__Group__3 : rule__BuildEnvironment__Group__3__Impl ;
    public final void rule__BuildEnvironment__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2268:1: ( rule__BuildEnvironment__Group__3__Impl )
            // InternalDomainmodel.g:2269:2: rule__BuildEnvironment__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group__3__Impl();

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
    // $ANTLR end "rule__BuildEnvironment__Group__3"


    // $ANTLR start "rule__BuildEnvironment__Group__3__Impl"
    // InternalDomainmodel.g:2275:1: rule__BuildEnvironment__Group__3__Impl : ( ')' ) ;
    public final void rule__BuildEnvironment__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2279:1: ( ( ')' ) )
            // InternalDomainmodel.g:2280:1: ( ')' )
            {
            // InternalDomainmodel.g:2280:1: ( ')' )
            // InternalDomainmodel.g:2281:2: ')'
            {
             before(grammarAccess.getBuildEnvironmentAccess().getRightParenthesisKeyword_3()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getRightParenthesisKeyword_3()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group__3__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_0__0"
    // InternalDomainmodel.g:2291:1: rule__BuildEnvironment__Group_2_0__0 : rule__BuildEnvironment__Group_2_0__0__Impl rule__BuildEnvironment__Group_2_0__1 ;
    public final void rule__BuildEnvironment__Group_2_0__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2295:1: ( rule__BuildEnvironment__Group_2_0__0__Impl rule__BuildEnvironment__Group_2_0__1 )
            // InternalDomainmodel.g:2296:2: rule__BuildEnvironment__Group_2_0__0__Impl rule__BuildEnvironment__Group_2_0__1
            {
            pushFollow(FOLLOW_17);
            rule__BuildEnvironment__Group_2_0__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_0__1();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_0__0"


    // $ANTLR start "rule__BuildEnvironment__Group_2_0__0__Impl"
    // InternalDomainmodel.g:2303:1: rule__BuildEnvironment__Group_2_0__0__Impl : ( 'map' ) ;
    public final void rule__BuildEnvironment__Group_2_0__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2307:1: ( ( 'map' ) )
            // InternalDomainmodel.g:2308:1: ( 'map' )
            {
            // InternalDomainmodel.g:2308:1: ( 'map' )
            // InternalDomainmodel.g:2309:2: 'map'
            {
             before(grammarAccess.getBuildEnvironmentAccess().getMapKeyword_2_0_0()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getMapKeyword_2_0_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_0__0__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_0__1"
    // InternalDomainmodel.g:2318:1: rule__BuildEnvironment__Group_2_0__1 : rule__BuildEnvironment__Group_2_0__1__Impl rule__BuildEnvironment__Group_2_0__2 ;
    public final void rule__BuildEnvironment__Group_2_0__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2322:1: ( rule__BuildEnvironment__Group_2_0__1__Impl rule__BuildEnvironment__Group_2_0__2 )
            // InternalDomainmodel.g:2323:2: rule__BuildEnvironment__Group_2_0__1__Impl rule__BuildEnvironment__Group_2_0__2
            {
            pushFollow(FOLLOW_6);
            rule__BuildEnvironment__Group_2_0__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_0__2();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_0__1"


    // $ANTLR start "rule__BuildEnvironment__Group_2_0__1__Impl"
    // InternalDomainmodel.g:2330:1: rule__BuildEnvironment__Group_2_0__1__Impl : ( '=' ) ;
    public final void rule__BuildEnvironment__Group_2_0__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2334:1: ( ( '=' ) )
            // InternalDomainmodel.g:2335:1: ( '=' )
            {
            // InternalDomainmodel.g:2335:1: ( '=' )
            // InternalDomainmodel.g:2336:2: '='
            {
             before(grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_0_1()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_0_1()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_0__1__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_0__2"
    // InternalDomainmodel.g:2345:1: rule__BuildEnvironment__Group_2_0__2 : rule__BuildEnvironment__Group_2_0__2__Impl ;
    public final void rule__BuildEnvironment__Group_2_0__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2349:1: ( rule__BuildEnvironment__Group_2_0__2__Impl )
            // InternalDomainmodel.g:2350:2: rule__BuildEnvironment__Group_2_0__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_0__2__Impl();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_0__2"


    // $ANTLR start "rule__BuildEnvironment__Group_2_0__2__Impl"
    // InternalDomainmodel.g:2356:1: rule__BuildEnvironment__Group_2_0__2__Impl : ( ( rule__BuildEnvironment__MapAssignment_2_0_2 ) ) ;
    public final void rule__BuildEnvironment__Group_2_0__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2360:1: ( ( ( rule__BuildEnvironment__MapAssignment_2_0_2 ) ) )
            // InternalDomainmodel.g:2361:1: ( ( rule__BuildEnvironment__MapAssignment_2_0_2 ) )
            {
            // InternalDomainmodel.g:2361:1: ( ( rule__BuildEnvironment__MapAssignment_2_0_2 ) )
            // InternalDomainmodel.g:2362:2: ( rule__BuildEnvironment__MapAssignment_2_0_2 )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getMapAssignment_2_0_2()); 
            // InternalDomainmodel.g:2363:2: ( rule__BuildEnvironment__MapAssignment_2_0_2 )
            // InternalDomainmodel.g:2363:3: rule__BuildEnvironment__MapAssignment_2_0_2
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__MapAssignment_2_0_2();

            state._fsp--;


            }

             after(grammarAccess.getBuildEnvironmentAccess().getMapAssignment_2_0_2()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_0__2__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__0"
    // InternalDomainmodel.g:2372:1: rule__BuildEnvironment__Group_2_1__0 : rule__BuildEnvironment__Group_2_1__0__Impl rule__BuildEnvironment__Group_2_1__1 ;
    public final void rule__BuildEnvironment__Group_2_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2376:1: ( rule__BuildEnvironment__Group_2_1__0__Impl rule__BuildEnvironment__Group_2_1__1 )
            // InternalDomainmodel.g:2377:2: rule__BuildEnvironment__Group_2_1__0__Impl rule__BuildEnvironment__Group_2_1__1
            {
            pushFollow(FOLLOW_17);
            rule__BuildEnvironment__Group_2_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_1__1();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__0"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__0__Impl"
    // InternalDomainmodel.g:2384:1: rule__BuildEnvironment__Group_2_1__0__Impl : ( 'obstacles' ) ;
    public final void rule__BuildEnvironment__Group_2_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2388:1: ( ( 'obstacles' ) )
            // InternalDomainmodel.g:2389:1: ( 'obstacles' )
            {
            // InternalDomainmodel.g:2389:1: ( 'obstacles' )
            // InternalDomainmodel.g:2390:2: 'obstacles'
            {
             before(grammarAccess.getBuildEnvironmentAccess().getObstaclesKeyword_2_1_0()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getObstaclesKeyword_2_1_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__0__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__1"
    // InternalDomainmodel.g:2399:1: rule__BuildEnvironment__Group_2_1__1 : rule__BuildEnvironment__Group_2_1__1__Impl rule__BuildEnvironment__Group_2_1__2 ;
    public final void rule__BuildEnvironment__Group_2_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2403:1: ( rule__BuildEnvironment__Group_2_1__1__Impl rule__BuildEnvironment__Group_2_1__2 )
            // InternalDomainmodel.g:2404:2: rule__BuildEnvironment__Group_2_1__1__Impl rule__BuildEnvironment__Group_2_1__2
            {
            pushFollow(FOLLOW_18);
            rule__BuildEnvironment__Group_2_1__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_1__2();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__1"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__1__Impl"
    // InternalDomainmodel.g:2411:1: rule__BuildEnvironment__Group_2_1__1__Impl : ( '=' ) ;
    public final void rule__BuildEnvironment__Group_2_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2415:1: ( ( '=' ) )
            // InternalDomainmodel.g:2416:1: ( '=' )
            {
            // InternalDomainmodel.g:2416:1: ( '=' )
            // InternalDomainmodel.g:2417:2: '='
            {
             before(grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_1_1()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_1_1()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__1__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__2"
    // InternalDomainmodel.g:2426:1: rule__BuildEnvironment__Group_2_1__2 : rule__BuildEnvironment__Group_2_1__2__Impl rule__BuildEnvironment__Group_2_1__3 ;
    public final void rule__BuildEnvironment__Group_2_1__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2430:1: ( rule__BuildEnvironment__Group_2_1__2__Impl rule__BuildEnvironment__Group_2_1__3 )
            // InternalDomainmodel.g:2431:2: rule__BuildEnvironment__Group_2_1__2__Impl rule__BuildEnvironment__Group_2_1__3
            {
            pushFollow(FOLLOW_6);
            rule__BuildEnvironment__Group_2_1__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_1__3();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__2"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__2__Impl"
    // InternalDomainmodel.g:2438:1: rule__BuildEnvironment__Group_2_1__2__Impl : ( '[' ) ;
    public final void rule__BuildEnvironment__Group_2_1__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2442:1: ( ( '[' ) )
            // InternalDomainmodel.g:2443:1: ( '[' )
            {
            // InternalDomainmodel.g:2443:1: ( '[' )
            // InternalDomainmodel.g:2444:2: '['
            {
             before(grammarAccess.getBuildEnvironmentAccess().getLeftSquareBracketKeyword_2_1_2()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getLeftSquareBracketKeyword_2_1_2()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__2__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__3"
    // InternalDomainmodel.g:2453:1: rule__BuildEnvironment__Group_2_1__3 : rule__BuildEnvironment__Group_2_1__3__Impl rule__BuildEnvironment__Group_2_1__4 ;
    public final void rule__BuildEnvironment__Group_2_1__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2457:1: ( rule__BuildEnvironment__Group_2_1__3__Impl rule__BuildEnvironment__Group_2_1__4 )
            // InternalDomainmodel.g:2458:2: rule__BuildEnvironment__Group_2_1__3__Impl rule__BuildEnvironment__Group_2_1__4
            {
            pushFollow(FOLLOW_19);
            rule__BuildEnvironment__Group_2_1__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_1__4();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__3"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__3__Impl"
    // InternalDomainmodel.g:2465:1: rule__BuildEnvironment__Group_2_1__3__Impl : ( ( rule__BuildEnvironment__ObstaclesAssignment_2_1_3 ) ) ;
    public final void rule__BuildEnvironment__Group_2_1__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2469:1: ( ( ( rule__BuildEnvironment__ObstaclesAssignment_2_1_3 ) ) )
            // InternalDomainmodel.g:2470:1: ( ( rule__BuildEnvironment__ObstaclesAssignment_2_1_3 ) )
            {
            // InternalDomainmodel.g:2470:1: ( ( rule__BuildEnvironment__ObstaclesAssignment_2_1_3 ) )
            // InternalDomainmodel.g:2471:2: ( rule__BuildEnvironment__ObstaclesAssignment_2_1_3 )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getObstaclesAssignment_2_1_3()); 
            // InternalDomainmodel.g:2472:2: ( rule__BuildEnvironment__ObstaclesAssignment_2_1_3 )
            // InternalDomainmodel.g:2472:3: rule__BuildEnvironment__ObstaclesAssignment_2_1_3
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__ObstaclesAssignment_2_1_3();

            state._fsp--;


            }

             after(grammarAccess.getBuildEnvironmentAccess().getObstaclesAssignment_2_1_3()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__3__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__4"
    // InternalDomainmodel.g:2480:1: rule__BuildEnvironment__Group_2_1__4 : rule__BuildEnvironment__Group_2_1__4__Impl rule__BuildEnvironment__Group_2_1__5 ;
    public final void rule__BuildEnvironment__Group_2_1__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2484:1: ( rule__BuildEnvironment__Group_2_1__4__Impl rule__BuildEnvironment__Group_2_1__5 )
            // InternalDomainmodel.g:2485:2: rule__BuildEnvironment__Group_2_1__4__Impl rule__BuildEnvironment__Group_2_1__5
            {
            pushFollow(FOLLOW_19);
            rule__BuildEnvironment__Group_2_1__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_1__5();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__4"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__4__Impl"
    // InternalDomainmodel.g:2492:1: rule__BuildEnvironment__Group_2_1__4__Impl : ( ( rule__BuildEnvironment__Group_2_1_4__0 )* ) ;
    public final void rule__BuildEnvironment__Group_2_1__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2496:1: ( ( ( rule__BuildEnvironment__Group_2_1_4__0 )* ) )
            // InternalDomainmodel.g:2497:1: ( ( rule__BuildEnvironment__Group_2_1_4__0 )* )
            {
            // InternalDomainmodel.g:2497:1: ( ( rule__BuildEnvironment__Group_2_1_4__0 )* )
            // InternalDomainmodel.g:2498:2: ( rule__BuildEnvironment__Group_2_1_4__0 )*
            {
             before(grammarAccess.getBuildEnvironmentAccess().getGroup_2_1_4()); 
            // InternalDomainmodel.g:2499:2: ( rule__BuildEnvironment__Group_2_1_4__0 )*
            loop16:
            do {
                int alt16=2;
                int LA16_0 = input.LA(1);

                if ( (LA16_0==38) ) {
                    alt16=1;
                }


                switch (alt16) {
            	case 1 :
            	    // InternalDomainmodel.g:2499:3: rule__BuildEnvironment__Group_2_1_4__0
            	    {
            	    pushFollow(FOLLOW_20);
            	    rule__BuildEnvironment__Group_2_1_4__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop16;
                }
            } while (true);

             after(grammarAccess.getBuildEnvironmentAccess().getGroup_2_1_4()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__4__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__5"
    // InternalDomainmodel.g:2507:1: rule__BuildEnvironment__Group_2_1__5 : rule__BuildEnvironment__Group_2_1__5__Impl ;
    public final void rule__BuildEnvironment__Group_2_1__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2511:1: ( rule__BuildEnvironment__Group_2_1__5__Impl )
            // InternalDomainmodel.g:2512:2: rule__BuildEnvironment__Group_2_1__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_1__5__Impl();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__5"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1__5__Impl"
    // InternalDomainmodel.g:2518:1: rule__BuildEnvironment__Group_2_1__5__Impl : ( ']' ) ;
    public final void rule__BuildEnvironment__Group_2_1__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2522:1: ( ( ']' ) )
            // InternalDomainmodel.g:2523:1: ( ']' )
            {
            // InternalDomainmodel.g:2523:1: ( ']' )
            // InternalDomainmodel.g:2524:2: ']'
            {
             before(grammarAccess.getBuildEnvironmentAccess().getRightSquareBracketKeyword_2_1_5()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getRightSquareBracketKeyword_2_1_5()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1__5__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1_4__0"
    // InternalDomainmodel.g:2534:1: rule__BuildEnvironment__Group_2_1_4__0 : rule__BuildEnvironment__Group_2_1_4__0__Impl rule__BuildEnvironment__Group_2_1_4__1 ;
    public final void rule__BuildEnvironment__Group_2_1_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2538:1: ( rule__BuildEnvironment__Group_2_1_4__0__Impl rule__BuildEnvironment__Group_2_1_4__1 )
            // InternalDomainmodel.g:2539:2: rule__BuildEnvironment__Group_2_1_4__0__Impl rule__BuildEnvironment__Group_2_1_4__1
            {
            pushFollow(FOLLOW_6);
            rule__BuildEnvironment__Group_2_1_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_1_4__1();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1_4__0"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1_4__0__Impl"
    // InternalDomainmodel.g:2546:1: rule__BuildEnvironment__Group_2_1_4__0__Impl : ( ',' ) ;
    public final void rule__BuildEnvironment__Group_2_1_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2550:1: ( ( ',' ) )
            // InternalDomainmodel.g:2551:1: ( ',' )
            {
            // InternalDomainmodel.g:2551:1: ( ',' )
            // InternalDomainmodel.g:2552:2: ','
            {
             before(grammarAccess.getBuildEnvironmentAccess().getCommaKeyword_2_1_4_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getCommaKeyword_2_1_4_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1_4__0__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1_4__1"
    // InternalDomainmodel.g:2561:1: rule__BuildEnvironment__Group_2_1_4__1 : rule__BuildEnvironment__Group_2_1_4__1__Impl ;
    public final void rule__BuildEnvironment__Group_2_1_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2565:1: ( rule__BuildEnvironment__Group_2_1_4__1__Impl )
            // InternalDomainmodel.g:2566:2: rule__BuildEnvironment__Group_2_1_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_1_4__1__Impl();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1_4__1"


    // $ANTLR start "rule__BuildEnvironment__Group_2_1_4__1__Impl"
    // InternalDomainmodel.g:2572:1: rule__BuildEnvironment__Group_2_1_4__1__Impl : ( ( rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1 ) ) ;
    public final void rule__BuildEnvironment__Group_2_1_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2576:1: ( ( ( rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1 ) ) )
            // InternalDomainmodel.g:2577:1: ( ( rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1 ) )
            {
            // InternalDomainmodel.g:2577:1: ( ( rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1 ) )
            // InternalDomainmodel.g:2578:2: ( rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1 )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getObstaclesAssignment_2_1_4_1()); 
            // InternalDomainmodel.g:2579:2: ( rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1 )
            // InternalDomainmodel.g:2579:3: rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1();

            state._fsp--;


            }

             after(grammarAccess.getBuildEnvironmentAccess().getObstaclesAssignment_2_1_4_1()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_1_4__1__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__0"
    // InternalDomainmodel.g:2588:1: rule__BuildEnvironment__Group_2_2__0 : rule__BuildEnvironment__Group_2_2__0__Impl rule__BuildEnvironment__Group_2_2__1 ;
    public final void rule__BuildEnvironment__Group_2_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2592:1: ( rule__BuildEnvironment__Group_2_2__0__Impl rule__BuildEnvironment__Group_2_2__1 )
            // InternalDomainmodel.g:2593:2: rule__BuildEnvironment__Group_2_2__0__Impl rule__BuildEnvironment__Group_2_2__1
            {
            pushFollow(FOLLOW_17);
            rule__BuildEnvironment__Group_2_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_2__1();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__0"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__0__Impl"
    // InternalDomainmodel.g:2600:1: rule__BuildEnvironment__Group_2_2__0__Impl : ( 'drones' ) ;
    public final void rule__BuildEnvironment__Group_2_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2604:1: ( ( 'drones' ) )
            // InternalDomainmodel.g:2605:1: ( 'drones' )
            {
            // InternalDomainmodel.g:2605:1: ( 'drones' )
            // InternalDomainmodel.g:2606:2: 'drones'
            {
             before(grammarAccess.getBuildEnvironmentAccess().getDronesKeyword_2_2_0()); 
            match(input,39,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getDronesKeyword_2_2_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__0__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__1"
    // InternalDomainmodel.g:2615:1: rule__BuildEnvironment__Group_2_2__1 : rule__BuildEnvironment__Group_2_2__1__Impl rule__BuildEnvironment__Group_2_2__2 ;
    public final void rule__BuildEnvironment__Group_2_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2619:1: ( rule__BuildEnvironment__Group_2_2__1__Impl rule__BuildEnvironment__Group_2_2__2 )
            // InternalDomainmodel.g:2620:2: rule__BuildEnvironment__Group_2_2__1__Impl rule__BuildEnvironment__Group_2_2__2
            {
            pushFollow(FOLLOW_18);
            rule__BuildEnvironment__Group_2_2__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_2__2();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__1"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__1__Impl"
    // InternalDomainmodel.g:2627:1: rule__BuildEnvironment__Group_2_2__1__Impl : ( '=' ) ;
    public final void rule__BuildEnvironment__Group_2_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2631:1: ( ( '=' ) )
            // InternalDomainmodel.g:2632:1: ( '=' )
            {
            // InternalDomainmodel.g:2632:1: ( '=' )
            // InternalDomainmodel.g:2633:2: '='
            {
             before(grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_2_1()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_2_1()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__1__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__2"
    // InternalDomainmodel.g:2642:1: rule__BuildEnvironment__Group_2_2__2 : rule__BuildEnvironment__Group_2_2__2__Impl rule__BuildEnvironment__Group_2_2__3 ;
    public final void rule__BuildEnvironment__Group_2_2__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2646:1: ( rule__BuildEnvironment__Group_2_2__2__Impl rule__BuildEnvironment__Group_2_2__3 )
            // InternalDomainmodel.g:2647:2: rule__BuildEnvironment__Group_2_2__2__Impl rule__BuildEnvironment__Group_2_2__3
            {
            pushFollow(FOLLOW_6);
            rule__BuildEnvironment__Group_2_2__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_2__3();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__2"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__2__Impl"
    // InternalDomainmodel.g:2654:1: rule__BuildEnvironment__Group_2_2__2__Impl : ( '[' ) ;
    public final void rule__BuildEnvironment__Group_2_2__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2658:1: ( ( '[' ) )
            // InternalDomainmodel.g:2659:1: ( '[' )
            {
            // InternalDomainmodel.g:2659:1: ( '[' )
            // InternalDomainmodel.g:2660:2: '['
            {
             before(grammarAccess.getBuildEnvironmentAccess().getLeftSquareBracketKeyword_2_2_2()); 
            match(input,36,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getLeftSquareBracketKeyword_2_2_2()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__2__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__3"
    // InternalDomainmodel.g:2669:1: rule__BuildEnvironment__Group_2_2__3 : rule__BuildEnvironment__Group_2_2__3__Impl rule__BuildEnvironment__Group_2_2__4 ;
    public final void rule__BuildEnvironment__Group_2_2__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2673:1: ( rule__BuildEnvironment__Group_2_2__3__Impl rule__BuildEnvironment__Group_2_2__4 )
            // InternalDomainmodel.g:2674:2: rule__BuildEnvironment__Group_2_2__3__Impl rule__BuildEnvironment__Group_2_2__4
            {
            pushFollow(FOLLOW_19);
            rule__BuildEnvironment__Group_2_2__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_2__4();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__3"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__3__Impl"
    // InternalDomainmodel.g:2681:1: rule__BuildEnvironment__Group_2_2__3__Impl : ( ( rule__BuildEnvironment__DronesAssignment_2_2_3 ) ) ;
    public final void rule__BuildEnvironment__Group_2_2__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2685:1: ( ( ( rule__BuildEnvironment__DronesAssignment_2_2_3 ) ) )
            // InternalDomainmodel.g:2686:1: ( ( rule__BuildEnvironment__DronesAssignment_2_2_3 ) )
            {
            // InternalDomainmodel.g:2686:1: ( ( rule__BuildEnvironment__DronesAssignment_2_2_3 ) )
            // InternalDomainmodel.g:2687:2: ( rule__BuildEnvironment__DronesAssignment_2_2_3 )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getDronesAssignment_2_2_3()); 
            // InternalDomainmodel.g:2688:2: ( rule__BuildEnvironment__DronesAssignment_2_2_3 )
            // InternalDomainmodel.g:2688:3: rule__BuildEnvironment__DronesAssignment_2_2_3
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__DronesAssignment_2_2_3();

            state._fsp--;


            }

             after(grammarAccess.getBuildEnvironmentAccess().getDronesAssignment_2_2_3()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__3__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__4"
    // InternalDomainmodel.g:2696:1: rule__BuildEnvironment__Group_2_2__4 : rule__BuildEnvironment__Group_2_2__4__Impl rule__BuildEnvironment__Group_2_2__5 ;
    public final void rule__BuildEnvironment__Group_2_2__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2700:1: ( rule__BuildEnvironment__Group_2_2__4__Impl rule__BuildEnvironment__Group_2_2__5 )
            // InternalDomainmodel.g:2701:2: rule__BuildEnvironment__Group_2_2__4__Impl rule__BuildEnvironment__Group_2_2__5
            {
            pushFollow(FOLLOW_19);
            rule__BuildEnvironment__Group_2_2__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_2__5();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__4"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__4__Impl"
    // InternalDomainmodel.g:2708:1: rule__BuildEnvironment__Group_2_2__4__Impl : ( ( rule__BuildEnvironment__Group_2_2_4__0 )* ) ;
    public final void rule__BuildEnvironment__Group_2_2__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2712:1: ( ( ( rule__BuildEnvironment__Group_2_2_4__0 )* ) )
            // InternalDomainmodel.g:2713:1: ( ( rule__BuildEnvironment__Group_2_2_4__0 )* )
            {
            // InternalDomainmodel.g:2713:1: ( ( rule__BuildEnvironment__Group_2_2_4__0 )* )
            // InternalDomainmodel.g:2714:2: ( rule__BuildEnvironment__Group_2_2_4__0 )*
            {
             before(grammarAccess.getBuildEnvironmentAccess().getGroup_2_2_4()); 
            // InternalDomainmodel.g:2715:2: ( rule__BuildEnvironment__Group_2_2_4__0 )*
            loop17:
            do {
                int alt17=2;
                int LA17_0 = input.LA(1);

                if ( (LA17_0==38) ) {
                    alt17=1;
                }


                switch (alt17) {
            	case 1 :
            	    // InternalDomainmodel.g:2715:3: rule__BuildEnvironment__Group_2_2_4__0
            	    {
            	    pushFollow(FOLLOW_20);
            	    rule__BuildEnvironment__Group_2_2_4__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop17;
                }
            } while (true);

             after(grammarAccess.getBuildEnvironmentAccess().getGroup_2_2_4()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__4__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__5"
    // InternalDomainmodel.g:2723:1: rule__BuildEnvironment__Group_2_2__5 : rule__BuildEnvironment__Group_2_2__5__Impl ;
    public final void rule__BuildEnvironment__Group_2_2__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2727:1: ( rule__BuildEnvironment__Group_2_2__5__Impl )
            // InternalDomainmodel.g:2728:2: rule__BuildEnvironment__Group_2_2__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_2__5__Impl();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__5"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2__5__Impl"
    // InternalDomainmodel.g:2734:1: rule__BuildEnvironment__Group_2_2__5__Impl : ( ']' ) ;
    public final void rule__BuildEnvironment__Group_2_2__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2738:1: ( ( ']' ) )
            // InternalDomainmodel.g:2739:1: ( ']' )
            {
            // InternalDomainmodel.g:2739:1: ( ']' )
            // InternalDomainmodel.g:2740:2: ']'
            {
             before(grammarAccess.getBuildEnvironmentAccess().getRightSquareBracketKeyword_2_2_5()); 
            match(input,37,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getRightSquareBracketKeyword_2_2_5()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2__5__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2_4__0"
    // InternalDomainmodel.g:2750:1: rule__BuildEnvironment__Group_2_2_4__0 : rule__BuildEnvironment__Group_2_2_4__0__Impl rule__BuildEnvironment__Group_2_2_4__1 ;
    public final void rule__BuildEnvironment__Group_2_2_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2754:1: ( rule__BuildEnvironment__Group_2_2_4__0__Impl rule__BuildEnvironment__Group_2_2_4__1 )
            // InternalDomainmodel.g:2755:2: rule__BuildEnvironment__Group_2_2_4__0__Impl rule__BuildEnvironment__Group_2_2_4__1
            {
            pushFollow(FOLLOW_6);
            rule__BuildEnvironment__Group_2_2_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_2_4__1();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2_4__0"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2_4__0__Impl"
    // InternalDomainmodel.g:2762:1: rule__BuildEnvironment__Group_2_2_4__0__Impl : ( ',' ) ;
    public final void rule__BuildEnvironment__Group_2_2_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2766:1: ( ( ',' ) )
            // InternalDomainmodel.g:2767:1: ( ',' )
            {
            // InternalDomainmodel.g:2767:1: ( ',' )
            // InternalDomainmodel.g:2768:2: ','
            {
             before(grammarAccess.getBuildEnvironmentAccess().getCommaKeyword_2_2_4_0()); 
            match(input,38,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getCommaKeyword_2_2_4_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2_4__0__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2_4__1"
    // InternalDomainmodel.g:2777:1: rule__BuildEnvironment__Group_2_2_4__1 : rule__BuildEnvironment__Group_2_2_4__1__Impl ;
    public final void rule__BuildEnvironment__Group_2_2_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2781:1: ( rule__BuildEnvironment__Group_2_2_4__1__Impl )
            // InternalDomainmodel.g:2782:2: rule__BuildEnvironment__Group_2_2_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_2_4__1__Impl();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2_4__1"


    // $ANTLR start "rule__BuildEnvironment__Group_2_2_4__1__Impl"
    // InternalDomainmodel.g:2788:1: rule__BuildEnvironment__Group_2_2_4__1__Impl : ( ( rule__BuildEnvironment__DronesAssignment_2_2_4_1 ) ) ;
    public final void rule__BuildEnvironment__Group_2_2_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2792:1: ( ( ( rule__BuildEnvironment__DronesAssignment_2_2_4_1 ) ) )
            // InternalDomainmodel.g:2793:1: ( ( rule__BuildEnvironment__DronesAssignment_2_2_4_1 ) )
            {
            // InternalDomainmodel.g:2793:1: ( ( rule__BuildEnvironment__DronesAssignment_2_2_4_1 ) )
            // InternalDomainmodel.g:2794:2: ( rule__BuildEnvironment__DronesAssignment_2_2_4_1 )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getDronesAssignment_2_2_4_1()); 
            // InternalDomainmodel.g:2795:2: ( rule__BuildEnvironment__DronesAssignment_2_2_4_1 )
            // InternalDomainmodel.g:2795:3: rule__BuildEnvironment__DronesAssignment_2_2_4_1
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__DronesAssignment_2_2_4_1();

            state._fsp--;


            }

             after(grammarAccess.getBuildEnvironmentAccess().getDronesAssignment_2_2_4_1()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_2_4__1__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_3__0"
    // InternalDomainmodel.g:2804:1: rule__BuildEnvironment__Group_2_3__0 : rule__BuildEnvironment__Group_2_3__0__Impl rule__BuildEnvironment__Group_2_3__1 ;
    public final void rule__BuildEnvironment__Group_2_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2808:1: ( rule__BuildEnvironment__Group_2_3__0__Impl rule__BuildEnvironment__Group_2_3__1 )
            // InternalDomainmodel.g:2809:2: rule__BuildEnvironment__Group_2_3__0__Impl rule__BuildEnvironment__Group_2_3__1
            {
            pushFollow(FOLLOW_17);
            rule__BuildEnvironment__Group_2_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_3__1();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_3__0"


    // $ANTLR start "rule__BuildEnvironment__Group_2_3__0__Impl"
    // InternalDomainmodel.g:2816:1: rule__BuildEnvironment__Group_2_3__0__Impl : ( 'stats' ) ;
    public final void rule__BuildEnvironment__Group_2_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2820:1: ( ( 'stats' ) )
            // InternalDomainmodel.g:2821:1: ( 'stats' )
            {
            // InternalDomainmodel.g:2821:1: ( 'stats' )
            // InternalDomainmodel.g:2822:2: 'stats'
            {
             before(grammarAccess.getBuildEnvironmentAccess().getStatsKeyword_2_3_0()); 
            match(input,40,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getStatsKeyword_2_3_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_3__0__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_3__1"
    // InternalDomainmodel.g:2831:1: rule__BuildEnvironment__Group_2_3__1 : rule__BuildEnvironment__Group_2_3__1__Impl rule__BuildEnvironment__Group_2_3__2 ;
    public final void rule__BuildEnvironment__Group_2_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2835:1: ( rule__BuildEnvironment__Group_2_3__1__Impl rule__BuildEnvironment__Group_2_3__2 )
            // InternalDomainmodel.g:2836:2: rule__BuildEnvironment__Group_2_3__1__Impl rule__BuildEnvironment__Group_2_3__2
            {
            pushFollow(FOLLOW_21);
            rule__BuildEnvironment__Group_2_3__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_3__2();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_3__1"


    // $ANTLR start "rule__BuildEnvironment__Group_2_3__1__Impl"
    // InternalDomainmodel.g:2843:1: rule__BuildEnvironment__Group_2_3__1__Impl : ( '=' ) ;
    public final void rule__BuildEnvironment__Group_2_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2847:1: ( ( '=' ) )
            // InternalDomainmodel.g:2848:1: ( '=' )
            {
            // InternalDomainmodel.g:2848:1: ( '=' )
            // InternalDomainmodel.g:2849:2: '='
            {
             before(grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_3_1()); 
            match(input,34,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getEqualsSignKeyword_2_3_1()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_3__1__Impl"


    // $ANTLR start "rule__BuildEnvironment__Group_2_3__2"
    // InternalDomainmodel.g:2858:1: rule__BuildEnvironment__Group_2_3__2 : rule__BuildEnvironment__Group_2_3__2__Impl ;
    public final void rule__BuildEnvironment__Group_2_3__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2862:1: ( rule__BuildEnvironment__Group_2_3__2__Impl )
            // InternalDomainmodel.g:2863:2: rule__BuildEnvironment__Group_2_3__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__Group_2_3__2__Impl();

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_3__2"


    // $ANTLR start "rule__BuildEnvironment__Group_2_3__2__Impl"
    // InternalDomainmodel.g:2869:1: rule__BuildEnvironment__Group_2_3__2__Impl : ( ( rule__BuildEnvironment__StatsAssignment_2_3_2 ) ) ;
    public final void rule__BuildEnvironment__Group_2_3__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2873:1: ( ( ( rule__BuildEnvironment__StatsAssignment_2_3_2 ) ) )
            // InternalDomainmodel.g:2874:1: ( ( rule__BuildEnvironment__StatsAssignment_2_3_2 ) )
            {
            // InternalDomainmodel.g:2874:1: ( ( rule__BuildEnvironment__StatsAssignment_2_3_2 ) )
            // InternalDomainmodel.g:2875:2: ( rule__BuildEnvironment__StatsAssignment_2_3_2 )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getStatsAssignment_2_3_2()); 
            // InternalDomainmodel.g:2876:2: ( rule__BuildEnvironment__StatsAssignment_2_3_2 )
            // InternalDomainmodel.g:2876:3: rule__BuildEnvironment__StatsAssignment_2_3_2
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__StatsAssignment_2_3_2();

            state._fsp--;


            }

             after(grammarAccess.getBuildEnvironmentAccess().getStatsAssignment_2_3_2()); 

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
    // $ANTLR end "rule__BuildEnvironment__Group_2_3__2__Impl"


    // $ANTLR start "rule__FLOAT__Group__0"
    // InternalDomainmodel.g:2885:1: rule__FLOAT__Group__0 : rule__FLOAT__Group__0__Impl rule__FLOAT__Group__1 ;
    public final void rule__FLOAT__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2889:1: ( rule__FLOAT__Group__0__Impl rule__FLOAT__Group__1 )
            // InternalDomainmodel.g:2890:2: rule__FLOAT__Group__0__Impl rule__FLOAT__Group__1
            {
            pushFollow(FOLLOW_22);
            rule__FLOAT__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FLOAT__Group__1();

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
    // $ANTLR end "rule__FLOAT__Group__0"


    // $ANTLR start "rule__FLOAT__Group__0__Impl"
    // InternalDomainmodel.g:2897:1: rule__FLOAT__Group__0__Impl : ( RULE_INT ) ;
    public final void rule__FLOAT__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2901:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:2902:1: ( RULE_INT )
            {
            // InternalDomainmodel.g:2902:1: ( RULE_INT )
            // InternalDomainmodel.g:2903:2: RULE_INT
            {
             before(grammarAccess.getFLOATAccess().getINTTerminalRuleCall_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getFLOATAccess().getINTTerminalRuleCall_0()); 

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
    // $ANTLR end "rule__FLOAT__Group__0__Impl"


    // $ANTLR start "rule__FLOAT__Group__1"
    // InternalDomainmodel.g:2912:1: rule__FLOAT__Group__1 : rule__FLOAT__Group__1__Impl ;
    public final void rule__FLOAT__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2916:1: ( rule__FLOAT__Group__1__Impl )
            // InternalDomainmodel.g:2917:2: rule__FLOAT__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__FLOAT__Group__1__Impl();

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
    // $ANTLR end "rule__FLOAT__Group__1"


    // $ANTLR start "rule__FLOAT__Group__1__Impl"
    // InternalDomainmodel.g:2923:1: rule__FLOAT__Group__1__Impl : ( ( rule__FLOAT__Group_1__0 )? ) ;
    public final void rule__FLOAT__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2927:1: ( ( ( rule__FLOAT__Group_1__0 )? ) )
            // InternalDomainmodel.g:2928:1: ( ( rule__FLOAT__Group_1__0 )? )
            {
            // InternalDomainmodel.g:2928:1: ( ( rule__FLOAT__Group_1__0 )? )
            // InternalDomainmodel.g:2929:2: ( rule__FLOAT__Group_1__0 )?
            {
             before(grammarAccess.getFLOATAccess().getGroup_1()); 
            // InternalDomainmodel.g:2930:2: ( rule__FLOAT__Group_1__0 )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==41) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalDomainmodel.g:2930:3: rule__FLOAT__Group_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__FLOAT__Group_1__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getFLOATAccess().getGroup_1()); 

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
    // $ANTLR end "rule__FLOAT__Group__1__Impl"


    // $ANTLR start "rule__FLOAT__Group_1__0"
    // InternalDomainmodel.g:2939:1: rule__FLOAT__Group_1__0 : rule__FLOAT__Group_1__0__Impl rule__FLOAT__Group_1__1 ;
    public final void rule__FLOAT__Group_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2943:1: ( rule__FLOAT__Group_1__0__Impl rule__FLOAT__Group_1__1 )
            // InternalDomainmodel.g:2944:2: rule__FLOAT__Group_1__0__Impl rule__FLOAT__Group_1__1
            {
            pushFollow(FOLLOW_4);
            rule__FLOAT__Group_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__FLOAT__Group_1__1();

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
    // $ANTLR end "rule__FLOAT__Group_1__0"


    // $ANTLR start "rule__FLOAT__Group_1__0__Impl"
    // InternalDomainmodel.g:2951:1: rule__FLOAT__Group_1__0__Impl : ( '.' ) ;
    public final void rule__FLOAT__Group_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2955:1: ( ( '.' ) )
            // InternalDomainmodel.g:2956:1: ( '.' )
            {
            // InternalDomainmodel.g:2956:1: ( '.' )
            // InternalDomainmodel.g:2957:2: '.'
            {
             before(grammarAccess.getFLOATAccess().getFullStopKeyword_1_0()); 
            match(input,41,FOLLOW_2); 
             after(grammarAccess.getFLOATAccess().getFullStopKeyword_1_0()); 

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
    // $ANTLR end "rule__FLOAT__Group_1__0__Impl"


    // $ANTLR start "rule__FLOAT__Group_1__1"
    // InternalDomainmodel.g:2966:1: rule__FLOAT__Group_1__1 : rule__FLOAT__Group_1__1__Impl ;
    public final void rule__FLOAT__Group_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2970:1: ( rule__FLOAT__Group_1__1__Impl )
            // InternalDomainmodel.g:2971:2: rule__FLOAT__Group_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__FLOAT__Group_1__1__Impl();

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
    // $ANTLR end "rule__FLOAT__Group_1__1"


    // $ANTLR start "rule__FLOAT__Group_1__1__Impl"
    // InternalDomainmodel.g:2977:1: rule__FLOAT__Group_1__1__Impl : ( ( RULE_INT )? ) ;
    public final void rule__FLOAT__Group_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:2981:1: ( ( ( RULE_INT )? ) )
            // InternalDomainmodel.g:2982:1: ( ( RULE_INT )? )
            {
            // InternalDomainmodel.g:2982:1: ( ( RULE_INT )? )
            // InternalDomainmodel.g:2983:2: ( RULE_INT )?
            {
             before(grammarAccess.getFLOATAccess().getINTTerminalRuleCall_1_1()); 
            // InternalDomainmodel.g:2984:2: ( RULE_INT )?
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==RULE_INT) ) {
                alt19=1;
            }
            switch (alt19) {
                case 1 :
                    // InternalDomainmodel.g:2984:3: RULE_INT
                    {
                    match(input,RULE_INT,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getFLOATAccess().getINTTerminalRuleCall_1_1()); 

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
    // $ANTLR end "rule__FLOAT__Group_1__1__Impl"


    // $ANTLR start "rule__BuildEnvironment__UnorderedGroup_2"
    // InternalDomainmodel.g:2993:1: rule__BuildEnvironment__UnorderedGroup_2 : rule__BuildEnvironment__UnorderedGroup_2__0 {...}?;
    public final void rule__BuildEnvironment__UnorderedGroup_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        		getUnorderedGroupHelper().enter(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
        	
        try {
            // InternalDomainmodel.g:2998:1: ( rule__BuildEnvironment__UnorderedGroup_2__0 {...}?)
            // InternalDomainmodel.g:2999:2: rule__BuildEnvironment__UnorderedGroup_2__0 {...}?
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__UnorderedGroup_2__0();

            state._fsp--;

            if ( ! getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2()) ) {
                throw new FailedPredicateException(input, "rule__BuildEnvironment__UnorderedGroup_2", "getUnorderedGroupHelper().canLeave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2())");
            }

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	getUnorderedGroupHelper().leave(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BuildEnvironment__UnorderedGroup_2"


    // $ANTLR start "rule__BuildEnvironment__UnorderedGroup_2__Impl"
    // InternalDomainmodel.g:3007:1: rule__BuildEnvironment__UnorderedGroup_2__Impl : ( ({...}? => ( ( ( rule__BuildEnvironment__Group_2_0__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_1__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_2__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_3__0 ) ) ) ) ) ;
    public final void rule__BuildEnvironment__UnorderedGroup_2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        		boolean selected = false;
        	
        try {
            // InternalDomainmodel.g:3012:1: ( ( ({...}? => ( ( ( rule__BuildEnvironment__Group_2_0__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_1__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_2__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_3__0 ) ) ) ) ) )
            // InternalDomainmodel.g:3013:3: ( ({...}? => ( ( ( rule__BuildEnvironment__Group_2_0__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_1__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_2__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_3__0 ) ) ) ) )
            {
            // InternalDomainmodel.g:3013:3: ( ({...}? => ( ( ( rule__BuildEnvironment__Group_2_0__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_1__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_2__0 ) ) ) ) | ({...}? => ( ( ( rule__BuildEnvironment__Group_2_3__0 ) ) ) ) )
            int alt20=4;
            int LA20_0 = input.LA(1);

            if ( LA20_0 == 33 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0) ) {
                alt20=1;
            }
            else if ( LA20_0 == 35 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1) ) {
                alt20=2;
            }
            else if ( LA20_0 == 39 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2) ) {
                alt20=3;
            }
            else if ( LA20_0 == 40 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3) ) {
                alt20=4;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 20, 0, input);

                throw nvae;
            }
            switch (alt20) {
                case 1 :
                    // InternalDomainmodel.g:3014:3: ({...}? => ( ( ( rule__BuildEnvironment__Group_2_0__0 ) ) ) )
                    {
                    // InternalDomainmodel.g:3014:3: ({...}? => ( ( ( rule__BuildEnvironment__Group_2_0__0 ) ) ) )
                    // InternalDomainmodel.g:3015:4: {...}? => ( ( ( rule__BuildEnvironment__Group_2_0__0 ) ) )
                    {
                    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0) ) {
                        throw new FailedPredicateException(input, "rule__BuildEnvironment__UnorderedGroup_2__Impl", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0)");
                    }
                    // InternalDomainmodel.g:3015:112: ( ( ( rule__BuildEnvironment__Group_2_0__0 ) ) )
                    // InternalDomainmodel.g:3016:5: ( ( rule__BuildEnvironment__Group_2_0__0 ) )
                    {

                    					getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0);
                    				

                    					selected = true;
                    				
                    // InternalDomainmodel.g:3022:5: ( ( rule__BuildEnvironment__Group_2_0__0 ) )
                    // InternalDomainmodel.g:3023:6: ( rule__BuildEnvironment__Group_2_0__0 )
                    {
                     before(grammarAccess.getBuildEnvironmentAccess().getGroup_2_0()); 
                    // InternalDomainmodel.g:3024:6: ( rule__BuildEnvironment__Group_2_0__0 )
                    // InternalDomainmodel.g:3024:7: rule__BuildEnvironment__Group_2_0__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__BuildEnvironment__Group_2_0__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getBuildEnvironmentAccess().getGroup_2_0()); 

                    }


                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalDomainmodel.g:3029:3: ({...}? => ( ( ( rule__BuildEnvironment__Group_2_1__0 ) ) ) )
                    {
                    // InternalDomainmodel.g:3029:3: ({...}? => ( ( ( rule__BuildEnvironment__Group_2_1__0 ) ) ) )
                    // InternalDomainmodel.g:3030:4: {...}? => ( ( ( rule__BuildEnvironment__Group_2_1__0 ) ) )
                    {
                    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1) ) {
                        throw new FailedPredicateException(input, "rule__BuildEnvironment__UnorderedGroup_2__Impl", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1)");
                    }
                    // InternalDomainmodel.g:3030:112: ( ( ( rule__BuildEnvironment__Group_2_1__0 ) ) )
                    // InternalDomainmodel.g:3031:5: ( ( rule__BuildEnvironment__Group_2_1__0 ) )
                    {

                    					getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1);
                    				

                    					selected = true;
                    				
                    // InternalDomainmodel.g:3037:5: ( ( rule__BuildEnvironment__Group_2_1__0 ) )
                    // InternalDomainmodel.g:3038:6: ( rule__BuildEnvironment__Group_2_1__0 )
                    {
                     before(grammarAccess.getBuildEnvironmentAccess().getGroup_2_1()); 
                    // InternalDomainmodel.g:3039:6: ( rule__BuildEnvironment__Group_2_1__0 )
                    // InternalDomainmodel.g:3039:7: rule__BuildEnvironment__Group_2_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__BuildEnvironment__Group_2_1__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getBuildEnvironmentAccess().getGroup_2_1()); 

                    }


                    }


                    }


                    }
                    break;
                case 3 :
                    // InternalDomainmodel.g:3044:3: ({...}? => ( ( ( rule__BuildEnvironment__Group_2_2__0 ) ) ) )
                    {
                    // InternalDomainmodel.g:3044:3: ({...}? => ( ( ( rule__BuildEnvironment__Group_2_2__0 ) ) ) )
                    // InternalDomainmodel.g:3045:4: {...}? => ( ( ( rule__BuildEnvironment__Group_2_2__0 ) ) )
                    {
                    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2) ) {
                        throw new FailedPredicateException(input, "rule__BuildEnvironment__UnorderedGroup_2__Impl", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2)");
                    }
                    // InternalDomainmodel.g:3045:112: ( ( ( rule__BuildEnvironment__Group_2_2__0 ) ) )
                    // InternalDomainmodel.g:3046:5: ( ( rule__BuildEnvironment__Group_2_2__0 ) )
                    {

                    					getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2);
                    				

                    					selected = true;
                    				
                    // InternalDomainmodel.g:3052:5: ( ( rule__BuildEnvironment__Group_2_2__0 ) )
                    // InternalDomainmodel.g:3053:6: ( rule__BuildEnvironment__Group_2_2__0 )
                    {
                     before(grammarAccess.getBuildEnvironmentAccess().getGroup_2_2()); 
                    // InternalDomainmodel.g:3054:6: ( rule__BuildEnvironment__Group_2_2__0 )
                    // InternalDomainmodel.g:3054:7: rule__BuildEnvironment__Group_2_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__BuildEnvironment__Group_2_2__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getBuildEnvironmentAccess().getGroup_2_2()); 

                    }


                    }


                    }


                    }
                    break;
                case 4 :
                    // InternalDomainmodel.g:3059:3: ({...}? => ( ( ( rule__BuildEnvironment__Group_2_3__0 ) ) ) )
                    {
                    // InternalDomainmodel.g:3059:3: ({...}? => ( ( ( rule__BuildEnvironment__Group_2_3__0 ) ) ) )
                    // InternalDomainmodel.g:3060:4: {...}? => ( ( ( rule__BuildEnvironment__Group_2_3__0 ) ) )
                    {
                    if ( ! getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3) ) {
                        throw new FailedPredicateException(input, "rule__BuildEnvironment__UnorderedGroup_2__Impl", "getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3)");
                    }
                    // InternalDomainmodel.g:3060:112: ( ( ( rule__BuildEnvironment__Group_2_3__0 ) ) )
                    // InternalDomainmodel.g:3061:5: ( ( rule__BuildEnvironment__Group_2_3__0 ) )
                    {

                    					getUnorderedGroupHelper().select(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3);
                    				

                    					selected = true;
                    				
                    // InternalDomainmodel.g:3067:5: ( ( rule__BuildEnvironment__Group_2_3__0 ) )
                    // InternalDomainmodel.g:3068:6: ( rule__BuildEnvironment__Group_2_3__0 )
                    {
                     before(grammarAccess.getBuildEnvironmentAccess().getGroup_2_3()); 
                    // InternalDomainmodel.g:3069:6: ( rule__BuildEnvironment__Group_2_3__0 )
                    // InternalDomainmodel.g:3069:7: rule__BuildEnvironment__Group_2_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__BuildEnvironment__Group_2_3__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getBuildEnvironmentAccess().getGroup_2_3()); 

                    }


                    }


                    }


                    }
                    break;

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	if (selected)
            		getUnorderedGroupHelper().returnFromSelection(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2());
            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BuildEnvironment__UnorderedGroup_2__Impl"


    // $ANTLR start "rule__BuildEnvironment__UnorderedGroup_2__0"
    // InternalDomainmodel.g:3082:1: rule__BuildEnvironment__UnorderedGroup_2__0 : rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__1 )? ;
    public final void rule__BuildEnvironment__UnorderedGroup_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3086:1: ( rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__1 )? )
            // InternalDomainmodel.g:3087:2: rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__1 )?
            {
            pushFollow(FOLLOW_23);
            rule__BuildEnvironment__UnorderedGroup_2__Impl();

            state._fsp--;

            // InternalDomainmodel.g:3088:2: ( rule__BuildEnvironment__UnorderedGroup_2__1 )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( LA21_0 == 33 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0) ) {
                alt21=1;
            }
            else if ( LA21_0 == 35 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1) ) {
                alt21=1;
            }
            else if ( LA21_0 == 39 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2) ) {
                alt21=1;
            }
            else if ( LA21_0 == 40 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalDomainmodel.g:3088:2: rule__BuildEnvironment__UnorderedGroup_2__1
                    {
                    pushFollow(FOLLOW_2);
                    rule__BuildEnvironment__UnorderedGroup_2__1();

                    state._fsp--;


                    }
                    break;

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
    // $ANTLR end "rule__BuildEnvironment__UnorderedGroup_2__0"


    // $ANTLR start "rule__BuildEnvironment__UnorderedGroup_2__1"
    // InternalDomainmodel.g:3094:1: rule__BuildEnvironment__UnorderedGroup_2__1 : rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__2 )? ;
    public final void rule__BuildEnvironment__UnorderedGroup_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3098:1: ( rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__2 )? )
            // InternalDomainmodel.g:3099:2: rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__2 )?
            {
            pushFollow(FOLLOW_23);
            rule__BuildEnvironment__UnorderedGroup_2__Impl();

            state._fsp--;

            // InternalDomainmodel.g:3100:2: ( rule__BuildEnvironment__UnorderedGroup_2__2 )?
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( LA22_0 == 33 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0) ) {
                alt22=1;
            }
            else if ( LA22_0 == 35 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1) ) {
                alt22=1;
            }
            else if ( LA22_0 == 39 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2) ) {
                alt22=1;
            }
            else if ( LA22_0 == 40 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3) ) {
                alt22=1;
            }
            switch (alt22) {
                case 1 :
                    // InternalDomainmodel.g:3100:2: rule__BuildEnvironment__UnorderedGroup_2__2
                    {
                    pushFollow(FOLLOW_2);
                    rule__BuildEnvironment__UnorderedGroup_2__2();

                    state._fsp--;


                    }
                    break;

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
    // $ANTLR end "rule__BuildEnvironment__UnorderedGroup_2__1"


    // $ANTLR start "rule__BuildEnvironment__UnorderedGroup_2__2"
    // InternalDomainmodel.g:3106:1: rule__BuildEnvironment__UnorderedGroup_2__2 : rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__3 )? ;
    public final void rule__BuildEnvironment__UnorderedGroup_2__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3110:1: ( rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__3 )? )
            // InternalDomainmodel.g:3111:2: rule__BuildEnvironment__UnorderedGroup_2__Impl ( rule__BuildEnvironment__UnorderedGroup_2__3 )?
            {
            pushFollow(FOLLOW_23);
            rule__BuildEnvironment__UnorderedGroup_2__Impl();

            state._fsp--;

            // InternalDomainmodel.g:3112:2: ( rule__BuildEnvironment__UnorderedGroup_2__3 )?
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( LA23_0 == 33 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 0) ) {
                alt23=1;
            }
            else if ( LA23_0 == 35 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 1) ) {
                alt23=1;
            }
            else if ( LA23_0 == 39 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 2) ) {
                alt23=1;
            }
            else if ( LA23_0 == 40 && getUnorderedGroupHelper().canSelect(grammarAccess.getBuildEnvironmentAccess().getUnorderedGroup_2(), 3) ) {
                alt23=1;
            }
            switch (alt23) {
                case 1 :
                    // InternalDomainmodel.g:3112:2: rule__BuildEnvironment__UnorderedGroup_2__3
                    {
                    pushFollow(FOLLOW_2);
                    rule__BuildEnvironment__UnorderedGroup_2__3();

                    state._fsp--;


                    }
                    break;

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
    // $ANTLR end "rule__BuildEnvironment__UnorderedGroup_2__2"


    // $ANTLR start "rule__BuildEnvironment__UnorderedGroup_2__3"
    // InternalDomainmodel.g:3118:1: rule__BuildEnvironment__UnorderedGroup_2__3 : rule__BuildEnvironment__UnorderedGroup_2__Impl ;
    public final void rule__BuildEnvironment__UnorderedGroup_2__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3122:1: ( rule__BuildEnvironment__UnorderedGroup_2__Impl )
            // InternalDomainmodel.g:3123:2: rule__BuildEnvironment__UnorderedGroup_2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BuildEnvironment__UnorderedGroup_2__Impl();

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
    // $ANTLR end "rule__BuildEnvironment__UnorderedGroup_2__3"


    // $ANTLR start "rule__DroneProgram__ElementsAssignment"
    // InternalDomainmodel.g:3130:1: rule__DroneProgram__ElementsAssignment : ( ruleElement ) ;
    public final void rule__DroneProgram__ElementsAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3134:1: ( ( ruleElement ) )
            // InternalDomainmodel.g:3135:2: ( ruleElement )
            {
            // InternalDomainmodel.g:3135:2: ( ruleElement )
            // InternalDomainmodel.g:3136:3: ruleElement
            {
             before(grammarAccess.getDroneProgramAccess().getElementsElementParserRuleCall_0()); 
            pushFollow(FOLLOW_2);
            ruleElement();

            state._fsp--;

             after(grammarAccess.getDroneProgramAccess().getElementsElementParserRuleCall_0()); 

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
    // $ANTLR end "rule__DroneProgram__ElementsAssignment"


    // $ANTLR start "rule__Coordinates2D__XAssignment_1"
    // InternalDomainmodel.g:3145:1: rule__Coordinates2D__XAssignment_1 : ( RULE_INT ) ;
    public final void rule__Coordinates2D__XAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3149:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:3150:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:3150:2: ( RULE_INT )
            // InternalDomainmodel.g:3151:3: RULE_INT
            {
             before(grammarAccess.getCoordinates2DAccess().getXINTTerminalRuleCall_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCoordinates2DAccess().getXINTTerminalRuleCall_1_0()); 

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
    // $ANTLR end "rule__Coordinates2D__XAssignment_1"


    // $ANTLR start "rule__Coordinates2D__YAssignment_2"
    // InternalDomainmodel.g:3160:1: rule__Coordinates2D__YAssignment_2 : ( RULE_INT ) ;
    public final void rule__Coordinates2D__YAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3164:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:3165:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:3165:2: ( RULE_INT )
            // InternalDomainmodel.g:3166:3: RULE_INT
            {
             before(grammarAccess.getCoordinates2DAccess().getYINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCoordinates2DAccess().getYINTTerminalRuleCall_2_0()); 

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
    // $ANTLR end "rule__Coordinates2D__YAssignment_2"


    // $ANTLR start "rule__Coordinates3D__XAssignment_1"
    // InternalDomainmodel.g:3175:1: rule__Coordinates3D__XAssignment_1 : ( RULE_INT ) ;
    public final void rule__Coordinates3D__XAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3179:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:3180:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:3180:2: ( RULE_INT )
            // InternalDomainmodel.g:3181:3: RULE_INT
            {
             before(grammarAccess.getCoordinates3DAccess().getXINTTerminalRuleCall_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCoordinates3DAccess().getXINTTerminalRuleCall_1_0()); 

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
    // $ANTLR end "rule__Coordinates3D__XAssignment_1"


    // $ANTLR start "rule__Coordinates3D__YAssignment_2"
    // InternalDomainmodel.g:3190:1: rule__Coordinates3D__YAssignment_2 : ( RULE_INT ) ;
    public final void rule__Coordinates3D__YAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3194:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:3195:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:3195:2: ( RULE_INT )
            // InternalDomainmodel.g:3196:3: RULE_INT
            {
             before(grammarAccess.getCoordinates3DAccess().getYINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCoordinates3DAccess().getYINTTerminalRuleCall_2_0()); 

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
    // $ANTLR end "rule__Coordinates3D__YAssignment_2"


    // $ANTLR start "rule__Coordinates3D__ZAssignment_3"
    // InternalDomainmodel.g:3205:1: rule__Coordinates3D__ZAssignment_3 : ( RULE_INT ) ;
    public final void rule__Coordinates3D__ZAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3209:1: ( ( RULE_INT ) )
            // InternalDomainmodel.g:3210:2: ( RULE_INT )
            {
            // InternalDomainmodel.g:3210:2: ( RULE_INT )
            // InternalDomainmodel.g:3211:3: RULE_INT
            {
             before(grammarAccess.getCoordinates3DAccess().getZINTTerminalRuleCall_3_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getCoordinates3DAccess().getZINTTerminalRuleCall_3_0()); 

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
    // $ANTLR end "rule__Coordinates3D__ZAssignment_3"


    // $ANTLR start "rule__CreateMap__NameAssignment_1"
    // InternalDomainmodel.g:3220:1: rule__CreateMap__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__CreateMap__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3224:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3225:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:3225:2: ( RULE_ID )
            // InternalDomainmodel.g:3226:3: RULE_ID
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


    // $ANTLR start "rule__CreateMap__AreaAssignment_4"
    // InternalDomainmodel.g:3235:1: rule__CreateMap__AreaAssignment_4 : ( ruleCoordinates ) ;
    public final void rule__CreateMap__AreaAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3239:1: ( ( ruleCoordinates ) )
            // InternalDomainmodel.g:3240:2: ( ruleCoordinates )
            {
            // InternalDomainmodel.g:3240:2: ( ruleCoordinates )
            // InternalDomainmodel.g:3241:3: ruleCoordinates
            {
             before(grammarAccess.getCreateMapAccess().getAreaCoordinatesParserRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleCoordinates();

            state._fsp--;

             after(grammarAccess.getCreateMapAccess().getAreaCoordinatesParserRuleCall_4_0()); 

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
    // $ANTLR end "rule__CreateMap__AreaAssignment_4"


    // $ANTLR start "rule__CreatePayload__NameAssignment_1"
    // InternalDomainmodel.g:3250:1: rule__CreatePayload__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__CreatePayload__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3254:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3255:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:3255:2: ( RULE_ID )
            // InternalDomainmodel.g:3256:3: RULE_ID
            {
             before(grammarAccess.getCreatePayloadAccess().getNameIDTerminalRuleCall_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreatePayloadAccess().getNameIDTerminalRuleCall_1_0()); 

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
    // $ANTLR end "rule__CreatePayload__NameAssignment_1"


    // $ANTLR start "rule__CreatePayload__MassAssignment_3_1"
    // InternalDomainmodel.g:3265:1: rule__CreatePayload__MassAssignment_3_1 : ( ruleFLOAT ) ;
    public final void rule__CreatePayload__MassAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3269:1: ( ( ruleFLOAT ) )
            // InternalDomainmodel.g:3270:2: ( ruleFLOAT )
            {
            // InternalDomainmodel.g:3270:2: ( ruleFLOAT )
            // InternalDomainmodel.g:3271:3: ruleFLOAT
            {
             before(grammarAccess.getCreatePayloadAccess().getMassFLOATParserRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleFLOAT();

            state._fsp--;

             after(grammarAccess.getCreatePayloadAccess().getMassFLOATParserRuleCall_3_1_0()); 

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
    // $ANTLR end "rule__CreatePayload__MassAssignment_3_1"


    // $ANTLR start "rule__CreateDrone__NameAssignment_1"
    // InternalDomainmodel.g:3280:1: rule__CreateDrone__NameAssignment_1 : ( RULE_ID ) ;
    public final void rule__CreateDrone__NameAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3284:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3285:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:3285:2: ( RULE_ID )
            // InternalDomainmodel.g:3286:3: RULE_ID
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


    // $ANTLR start "rule__CreateDrone__DroneNameAssignment_3_1"
    // InternalDomainmodel.g:3295:1: rule__CreateDrone__DroneNameAssignment_3_1 : ( RULE_STRING ) ;
    public final void rule__CreateDrone__DroneNameAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3299:1: ( ( RULE_STRING ) )
            // InternalDomainmodel.g:3300:2: ( RULE_STRING )
            {
            // InternalDomainmodel.g:3300:2: ( RULE_STRING )
            // InternalDomainmodel.g:3301:3: RULE_STRING
            {
             before(grammarAccess.getCreateDroneAccess().getDroneNameSTRINGTerminalRuleCall_3_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getDroneNameSTRINGTerminalRuleCall_3_1_0()); 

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
    // $ANTLR end "rule__CreateDrone__DroneNameAssignment_3_1"


    // $ANTLR start "rule__CreateDrone__MassAssignment_4_1"
    // InternalDomainmodel.g:3310:1: rule__CreateDrone__MassAssignment_4_1 : ( ruleFLOAT ) ;
    public final void rule__CreateDrone__MassAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3314:1: ( ( ruleFLOAT ) )
            // InternalDomainmodel.g:3315:2: ( ruleFLOAT )
            {
            // InternalDomainmodel.g:3315:2: ( ruleFLOAT )
            // InternalDomainmodel.g:3316:3: ruleFLOAT
            {
             before(grammarAccess.getCreateDroneAccess().getMassFLOATParserRuleCall_4_1_0()); 
            pushFollow(FOLLOW_2);
            ruleFLOAT();

            state._fsp--;

             after(grammarAccess.getCreateDroneAccess().getMassFLOATParserRuleCall_4_1_0()); 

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
    // $ANTLR end "rule__CreateDrone__MassAssignment_4_1"


    // $ANTLR start "rule__CreateDrone__SpeedAssignment_5_1"
    // InternalDomainmodel.g:3325:1: rule__CreateDrone__SpeedAssignment_5_1 : ( ruleFLOAT ) ;
    public final void rule__CreateDrone__SpeedAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3329:1: ( ( ruleFLOAT ) )
            // InternalDomainmodel.g:3330:2: ( ruleFLOAT )
            {
            // InternalDomainmodel.g:3330:2: ( ruleFLOAT )
            // InternalDomainmodel.g:3331:3: ruleFLOAT
            {
             before(grammarAccess.getCreateDroneAccess().getSpeedFLOATParserRuleCall_5_1_0()); 
            pushFollow(FOLLOW_2);
            ruleFLOAT();

            state._fsp--;

             after(grammarAccess.getCreateDroneAccess().getSpeedFLOATParserRuleCall_5_1_0()); 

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
    // $ANTLR end "rule__CreateDrone__SpeedAssignment_5_1"


    // $ANTLR start "rule__CreateDrone__EnergyAssignment_6_1"
    // InternalDomainmodel.g:3340:1: rule__CreateDrone__EnergyAssignment_6_1 : ( ruleFLOAT ) ;
    public final void rule__CreateDrone__EnergyAssignment_6_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3344:1: ( ( ruleFLOAT ) )
            // InternalDomainmodel.g:3345:2: ( ruleFLOAT )
            {
            // InternalDomainmodel.g:3345:2: ( ruleFLOAT )
            // InternalDomainmodel.g:3346:3: ruleFLOAT
            {
             before(grammarAccess.getCreateDroneAccess().getEnergyFLOATParserRuleCall_6_1_0()); 
            pushFollow(FOLLOW_2);
            ruleFLOAT();

            state._fsp--;

             after(grammarAccess.getCreateDroneAccess().getEnergyFLOATParserRuleCall_6_1_0()); 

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
    // $ANTLR end "rule__CreateDrone__EnergyAssignment_6_1"


    // $ANTLR start "rule__CreateDrone__StartAssignment_7_1"
    // InternalDomainmodel.g:3355:1: rule__CreateDrone__StartAssignment_7_1 : ( ruleCoordinates ) ;
    public final void rule__CreateDrone__StartAssignment_7_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3359:1: ( ( ruleCoordinates ) )
            // InternalDomainmodel.g:3360:2: ( ruleCoordinates )
            {
            // InternalDomainmodel.g:3360:2: ( ruleCoordinates )
            // InternalDomainmodel.g:3361:3: ruleCoordinates
            {
             before(grammarAccess.getCreateDroneAccess().getStartCoordinatesParserRuleCall_7_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCoordinates();

            state._fsp--;

             after(grammarAccess.getCreateDroneAccess().getStartCoordinatesParserRuleCall_7_1_0()); 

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
    // $ANTLR end "rule__CreateDrone__StartAssignment_7_1"


    // $ANTLR start "rule__CreateDrone__EndAssignment_8_1"
    // InternalDomainmodel.g:3370:1: rule__CreateDrone__EndAssignment_8_1 : ( ruleCoordinates ) ;
    public final void rule__CreateDrone__EndAssignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3374:1: ( ( ruleCoordinates ) )
            // InternalDomainmodel.g:3375:2: ( ruleCoordinates )
            {
            // InternalDomainmodel.g:3375:2: ( ruleCoordinates )
            // InternalDomainmodel.g:3376:3: ruleCoordinates
            {
             before(grammarAccess.getCreateDroneAccess().getEndCoordinatesParserRuleCall_8_1_0()); 
            pushFollow(FOLLOW_2);
            ruleCoordinates();

            state._fsp--;

             after(grammarAccess.getCreateDroneAccess().getEndCoordinatesParserRuleCall_8_1_0()); 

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
    // $ANTLR end "rule__CreateDrone__EndAssignment_8_1"


    // $ANTLR start "rule__CreateDrone__PayloadAssignment_9_1"
    // InternalDomainmodel.g:3385:1: rule__CreateDrone__PayloadAssignment_9_1 : ( ( RULE_ID ) ) ;
    public final void rule__CreateDrone__PayloadAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3389:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:3390:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:3390:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3391:3: ( RULE_ID )
            {
             before(grammarAccess.getCreateDroneAccess().getPayloadCreatePayloadCrossReference_9_1_0()); 
            // InternalDomainmodel.g:3392:3: ( RULE_ID )
            // InternalDomainmodel.g:3393:4: RULE_ID
            {
             before(grammarAccess.getCreateDroneAccess().getPayloadCreatePayloadIDTerminalRuleCall_9_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateDroneAccess().getPayloadCreatePayloadIDTerminalRuleCall_9_1_0_1()); 

            }

             after(grammarAccess.getCreateDroneAccess().getPayloadCreatePayloadCrossReference_9_1_0()); 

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
    // $ANTLR end "rule__CreateDrone__PayloadAssignment_9_1"


    // $ANTLR start "rule__ConfigCommand__DimensionCommandAssignment_1"
    // InternalDomainmodel.g:3404:1: rule__ConfigCommand__DimensionCommandAssignment_1 : ( ruleDimensionCommand ) ;
    public final void rule__ConfigCommand__DimensionCommandAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3408:1: ( ( ruleDimensionCommand ) )
            // InternalDomainmodel.g:3409:2: ( ruleDimensionCommand )
            {
            // InternalDomainmodel.g:3409:2: ( ruleDimensionCommand )
            // InternalDomainmodel.g:3410:3: ruleDimensionCommand
            {
             before(grammarAccess.getConfigCommandAccess().getDimensionCommandDimensionCommandParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleDimensionCommand();

            state._fsp--;

             after(grammarAccess.getConfigCommandAccess().getDimensionCommandDimensionCommandParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__ConfigCommand__DimensionCommandAssignment_1"


    // $ANTLR start "rule__DimensionCommand__DimensionAssignment_1"
    // InternalDomainmodel.g:3419:1: rule__DimensionCommand__DimensionAssignment_1 : ( ruleEnvironmentDimension ) ;
    public final void rule__DimensionCommand__DimensionAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3423:1: ( ( ruleEnvironmentDimension ) )
            // InternalDomainmodel.g:3424:2: ( ruleEnvironmentDimension )
            {
            // InternalDomainmodel.g:3424:2: ( ruleEnvironmentDimension )
            // InternalDomainmodel.g:3425:3: ruleEnvironmentDimension
            {
             before(grammarAccess.getDimensionCommandAccess().getDimensionEnvironmentDimensionParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEnvironmentDimension();

            state._fsp--;

             after(grammarAccess.getDimensionCommandAccess().getDimensionEnvironmentDimensionParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__DimensionCommand__DimensionAssignment_1"


    // $ANTLR start "rule__CreateObstacle__NameAssignment_0_1"
    // InternalDomainmodel.g:3434:1: rule__CreateObstacle__NameAssignment_0_1 : ( RULE_ID ) ;
    public final void rule__CreateObstacle__NameAssignment_0_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3438:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3439:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:3439:2: ( RULE_ID )
            // InternalDomainmodel.g:3440:3: RULE_ID
            {
             before(grammarAccess.getCreateObstacleAccess().getNameIDTerminalRuleCall_0_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateObstacleAccess().getNameIDTerminalRuleCall_0_1_0()); 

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
    // $ANTLR end "rule__CreateObstacle__NameAssignment_0_1"


    // $ANTLR start "rule__CreateObstacle__CoordinatesAssignment_0_3"
    // InternalDomainmodel.g:3449:1: rule__CreateObstacle__CoordinatesAssignment_0_3 : ( ruleCoordinates ) ;
    public final void rule__CreateObstacle__CoordinatesAssignment_0_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3453:1: ( ( ruleCoordinates ) )
            // InternalDomainmodel.g:3454:2: ( ruleCoordinates )
            {
            // InternalDomainmodel.g:3454:2: ( ruleCoordinates )
            // InternalDomainmodel.g:3455:3: ruleCoordinates
            {
             before(grammarAccess.getCreateObstacleAccess().getCoordinatesCoordinatesParserRuleCall_0_3_0()); 
            pushFollow(FOLLOW_2);
            ruleCoordinates();

            state._fsp--;

             after(grammarAccess.getCreateObstacleAccess().getCoordinatesCoordinatesParserRuleCall_0_3_0()); 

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
    // $ANTLR end "rule__CreateObstacle__CoordinatesAssignment_0_3"


    // $ANTLR start "rule__CreateObstacle__NameAssignment_1_1"
    // InternalDomainmodel.g:3464:1: rule__CreateObstacle__NameAssignment_1_1 : ( RULE_ID ) ;
    public final void rule__CreateObstacle__NameAssignment_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3468:1: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3469:2: ( RULE_ID )
            {
            // InternalDomainmodel.g:3469:2: ( RULE_ID )
            // InternalDomainmodel.g:3470:3: RULE_ID
            {
             before(grammarAccess.getCreateObstacleAccess().getNameIDTerminalRuleCall_1_1_0()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getCreateObstacleAccess().getNameIDTerminalRuleCall_1_1_0()); 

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
    // $ANTLR end "rule__CreateObstacle__NameAssignment_1_1"


    // $ANTLR start "rule__CreateObstacle__PathAssignment_1_3"
    // InternalDomainmodel.g:3479:1: rule__CreateObstacle__PathAssignment_1_3 : ( RULE_STRING ) ;
    public final void rule__CreateObstacle__PathAssignment_1_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3483:1: ( ( RULE_STRING ) )
            // InternalDomainmodel.g:3484:2: ( RULE_STRING )
            {
            // InternalDomainmodel.g:3484:2: ( RULE_STRING )
            // InternalDomainmodel.g:3485:3: RULE_STRING
            {
             before(grammarAccess.getCreateObstacleAccess().getPathSTRINGTerminalRuleCall_1_3_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCreateObstacleAccess().getPathSTRINGTerminalRuleCall_1_3_0()); 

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
    // $ANTLR end "rule__CreateObstacle__PathAssignment_1_3"


    // $ANTLR start "rule__BuildEnvironment__MapAssignment_2_0_2"
    // InternalDomainmodel.g:3494:1: rule__BuildEnvironment__MapAssignment_2_0_2 : ( ( RULE_ID ) ) ;
    public final void rule__BuildEnvironment__MapAssignment_2_0_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3498:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:3499:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:3499:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3500:3: ( RULE_ID )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getMapCreateMapCrossReference_2_0_2_0()); 
            // InternalDomainmodel.g:3501:3: ( RULE_ID )
            // InternalDomainmodel.g:3502:4: RULE_ID
            {
             before(grammarAccess.getBuildEnvironmentAccess().getMapCreateMapIDTerminalRuleCall_2_0_2_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getMapCreateMapIDTerminalRuleCall_2_0_2_0_1()); 

            }

             after(grammarAccess.getBuildEnvironmentAccess().getMapCreateMapCrossReference_2_0_2_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__MapAssignment_2_0_2"


    // $ANTLR start "rule__BuildEnvironment__ObstaclesAssignment_2_1_3"
    // InternalDomainmodel.g:3513:1: rule__BuildEnvironment__ObstaclesAssignment_2_1_3 : ( ( RULE_ID ) ) ;
    public final void rule__BuildEnvironment__ObstaclesAssignment_2_1_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3517:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:3518:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:3518:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3519:3: ( RULE_ID )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleCrossReference_2_1_3_0()); 
            // InternalDomainmodel.g:3520:3: ( RULE_ID )
            // InternalDomainmodel.g:3521:4: RULE_ID
            {
             before(grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleIDTerminalRuleCall_2_1_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleIDTerminalRuleCall_2_1_3_0_1()); 

            }

             after(grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleCrossReference_2_1_3_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__ObstaclesAssignment_2_1_3"


    // $ANTLR start "rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1"
    // InternalDomainmodel.g:3532:1: rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1 : ( ( RULE_ID ) ) ;
    public final void rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3536:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:3537:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:3537:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3538:3: ( RULE_ID )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleCrossReference_2_1_4_1_0()); 
            // InternalDomainmodel.g:3539:3: ( RULE_ID )
            // InternalDomainmodel.g:3540:4: RULE_ID
            {
             before(grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleIDTerminalRuleCall_2_1_4_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleIDTerminalRuleCall_2_1_4_1_0_1()); 

            }

             after(grammarAccess.getBuildEnvironmentAccess().getObstaclesCreateObstacleCrossReference_2_1_4_1_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__ObstaclesAssignment_2_1_4_1"


    // $ANTLR start "rule__BuildEnvironment__DronesAssignment_2_2_3"
    // InternalDomainmodel.g:3551:1: rule__BuildEnvironment__DronesAssignment_2_2_3 : ( ( RULE_ID ) ) ;
    public final void rule__BuildEnvironment__DronesAssignment_2_2_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3555:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:3556:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:3556:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3557:3: ( RULE_ID )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneCrossReference_2_2_3_0()); 
            // InternalDomainmodel.g:3558:3: ( RULE_ID )
            // InternalDomainmodel.g:3559:4: RULE_ID
            {
             before(grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneIDTerminalRuleCall_2_2_3_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneIDTerminalRuleCall_2_2_3_0_1()); 

            }

             after(grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneCrossReference_2_2_3_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__DronesAssignment_2_2_3"


    // $ANTLR start "rule__BuildEnvironment__DronesAssignment_2_2_4_1"
    // InternalDomainmodel.g:3570:1: rule__BuildEnvironment__DronesAssignment_2_2_4_1 : ( ( RULE_ID ) ) ;
    public final void rule__BuildEnvironment__DronesAssignment_2_2_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3574:1: ( ( ( RULE_ID ) ) )
            // InternalDomainmodel.g:3575:2: ( ( RULE_ID ) )
            {
            // InternalDomainmodel.g:3575:2: ( ( RULE_ID ) )
            // InternalDomainmodel.g:3576:3: ( RULE_ID )
            {
             before(grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneCrossReference_2_2_4_1_0()); 
            // InternalDomainmodel.g:3577:3: ( RULE_ID )
            // InternalDomainmodel.g:3578:4: RULE_ID
            {
             before(grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneIDTerminalRuleCall_2_2_4_1_0_1()); 
            match(input,RULE_ID,FOLLOW_2); 
             after(grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneIDTerminalRuleCall_2_2_4_1_0_1()); 

            }

             after(grammarAccess.getBuildEnvironmentAccess().getDronesCreateDroneCrossReference_2_2_4_1_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__DronesAssignment_2_2_4_1"


    // $ANTLR start "rule__BuildEnvironment__StatsAssignment_2_3_2"
    // InternalDomainmodel.g:3589:1: rule__BuildEnvironment__StatsAssignment_2_3_2 : ( ruleBOOL ) ;
    public final void rule__BuildEnvironment__StatsAssignment_2_3_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalDomainmodel.g:3593:1: ( ( ruleBOOL ) )
            // InternalDomainmodel.g:3594:2: ( ruleBOOL )
            {
            // InternalDomainmodel.g:3594:2: ( ruleBOOL )
            // InternalDomainmodel.g:3595:3: ruleBOOL
            {
             before(grammarAccess.getBuildEnvironmentAccess().getStatsBOOLParserRuleCall_2_3_2_0()); 
            pushFollow(FOLLOW_2);
            ruleBOOL();

            state._fsp--;

             after(grammarAccess.getBuildEnvironmentAccess().getStatsBOOLParserRuleCall_2_3_2_0()); 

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
    // $ANTLR end "rule__BuildEnvironment__StatsAssignment_2_3_2"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x00000001502A0002L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000110000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x000000000FD10000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000001800L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000008002L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000018A00000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000001000000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000006000000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000004000000002L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000000006000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000020000000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000018A00000002L});

}
