import { CopilotChat, HttpAgent, CopilotKitProvider } from "@copilotkit/react-core/v2";
import "@copilotkit/react-core/v2/styles.css";

const agent = new HttpAgent({url: "http://localhost:8090/agent"})

const LABELS_ES={
  chatInputPlaceHolder:"Escribe tu mensaje...",
  welcomeMessageText:"Hola, soy tu asistente virtual. En que puedo ayudarte hoy?",
  chatDisclaimerText:"Este chat es solo para fines de demostración. No comportas información sensible.",
  modalHeaderTitle:"Asistente virtual"
}
function App(){
  return(
      <>
        <CopilotKitProvider selfManagedAgents={{default:agent}}>
          <CopilotChat labels={LABELS_ES}/>
        </CopilotKitProvider>
      </>
  )
}
export default App