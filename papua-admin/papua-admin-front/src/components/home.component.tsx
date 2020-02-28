import React, {Component} from "react";
import {RouteComponentProps} from "react-router-dom";
import axios from 'axios';
import setAuthorizationToken from "../utils/setAuthorizationToken";
import {logout} from "../api/authActions";

class Home extends Component<RouteComponentProps, {}> {
    componentDidMount(): void {
        setAuthorizationToken();
        axios.get('/auth/me')
            .then(res => {
                console.log(res.data);      //to delete
                console.log(res.headers);   //to delete
            })
    }

    onClick = () => {
        logout()
            .then(() => this.props.history.push('/signin'));
    };

    render() {
        const button = axios.defaults.headers.common['Authorization'] ? <button onClick={this.onClick}>Logout</button>: null;
        return (
            <div className='component'>
                <h3>Home</h3>
                {button}
            </div>
        )
    }
}

export default Home;
