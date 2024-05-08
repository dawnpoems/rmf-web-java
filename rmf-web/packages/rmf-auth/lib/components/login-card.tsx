import { Button, TextField, Typography, styled } from '@mui/material';
import React, { useEffect } from 'react';

const prefix = 'login-card';
const classes = {
  container: `${prefix}-container`,
  title: `${prefix}-title`,
  logo: `${prefix}-logo`,
  input: `${prefix}-input`,
  button: `${prefix}-button`,
};
const StyledDiv = styled('div')(({ theme }) => ({
  [`&.${classes.container}`]: {
    display: 'flex',
    flexDirection: 'column',
    alignItems: 'center',
    borderStyle: 'none',
    borderRadius: 20,
    borderColor: 'black',
    padding: '70px',
    width: 'fit-content',
    minWidth: 250,
    backgroundColor: 'snow',
    boxShadow: theme.shadows[12],
  },
  [`& .${classes.title}`]: {
    color: '#44497a',
  },
  [`& .${classes.logo}`]: {
    width: 100,
    margin: '25px 0px 50px 0px',
  },
  [`& .${classes.input}`]: {
    margin: '10px 0px 10px 0px',
  },
  [`& .${classes.button}`]: {
    margin: '40px 0px 0px 0px',
  },
}));

export const LoginCard = React.forwardRef(
  (
    { title, logo, onLoginClick, onChangeForm, children }: LoginCardProps,
    ref: React.Ref<HTMLDivElement>,
  ): JSX.Element => {
    const [username, setUsername] = React.useState('');
    const [password, setPassword] = React.useState('');

    useEffect(()=>{
      onChangeForm && onChangeForm(username, password);
    }, [onChangeForm, username, password]);

    const onChange = (e: React.ChangeEvent<HTMLInputElement>) => {
      if (e.target.id === 'username') {
        setUsername(e.target.value);
      } else if (e.target.id === 'password') {
        setPassword(e.target.value);
      }
    };

    return (
      <StyledDiv ref={ref} className={classes.container}>
        <Typography variant="h4" className={classes.title}>
          {title}
        </Typography>
        <img src={logo} alt="" className={classes.logo} />
        <TextField
          variant="outlined"
          required
          fullWidth
          name="username"
          label="Username"
          id="username"
          onChange={onChange}
          autoComplete="current-user"
          className={classes.input}
        />
        <TextField
          variant="outlined"
          required
          fullWidth
          name="password"
          label="Password"
          type="password"
          id="password"
          onChange={onChange}
          autoComplete="current-password"
          className={classes.input}
        />
        <Button variant="contained" aria-label="Login" onClick={onLoginClick} className={classes.button}>
          Login
        </Button>
        {children}
      </StyledDiv>
    );
  },
);

export interface LoginCardProps extends React.PropsWithChildren<{}> {
  title: string,
  logo: string,
  onLoginClick?: React.MouseEventHandler,
  onChangeForm?: (...inputs: string[]) => void
}

export default LoginCard;
