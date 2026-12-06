export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Authorisation {
  id: string;
  limitAmount: number;
  externalId: string;
  term?: number;
  approvedBy: string;
  region: string;
  riskBand?: string;
  customerId: string;
  effectiveDate: string;
  createdAt?: string;
  priority: number;
  channel: string;
  reference?: string;
  branchCode: string;
  ratePercent: number;
  productCode?: string;
  status: string;
  expiryDate: string;
  currency?: string;
  dueDate: string;
  reasonCode: string;
  accountId?: string;
  amount: number;
  feeAmount: number;
  note?: string;
  active: boolean;
  attempts: number;
  updatedAt?: string;
  score: number;
}
