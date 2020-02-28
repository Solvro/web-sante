import React from 'react';
import SignIn from "./components/signin.component";
import {BrowserRouter, Route} from "react-router-dom";
import Home from "./components/home.component";

const App: React.FC = () => {
  return (
    <BrowserRouter>
      <Route exact path={'/'} component={Home}/>
      <Route path={'/signin'} component={SignIn}/>
      <Route path={'/signup'} component={SignIn}/>
      <Route path={'/me'} component={SignIn}/>
      <Route path={'/upload'} component={SignIn}/>
    </BrowserRouter>
  );
};

export default App;

export interface Authorization {
  accessToken: string;
  username: string;
}
