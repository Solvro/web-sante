import React, {ChangeEvent, Component, FormEvent} from "react";
import {login} from '../api/authActions';
import {RouteComponentProps} from "react-router-dom";

export interface LoginState {
  username?: string,
  password?: string,
}

export default class SignIn extends Component<RouteComponentProps, LoginState> {

  state: LoginState = {
    username: "",
    password: ""
  };

  onSubmit = (event: FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    login(this.state)
        .then( () => this.props.history.push('/'));
  };

  onChange = (event: ChangeEvent<HTMLInputElement>): void => {
    this.setState({
      [event.target.id]: event.target.value
    });
  };

  render() {
    return (
        <div className="container">
          <div className="row">
            <h4 className="center">Sign in</h4>
            <form className="col s6 offset-s3" onSubmit={this.onSubmit}>
              <div className="row">
                <div className="input-field col s12">
                  <label htmlFor="username">Login</label>
                  <input id="username" type="text" className="validate" onChange={this.onChange}/>
                </div>
              </div>
              <div className="row">
                <div className="input-field col s12">
                  <label htmlFor="password">Password</label>
                  <input id="password" type="password" className="validate" onChange={this.onChange}/>
                </div>
              </div>
              <button className="btn waves-effect waves-light" type="submit" name="action">Sign in!</button>
            </form>
          </div>
        </div>

    );
  }
};

