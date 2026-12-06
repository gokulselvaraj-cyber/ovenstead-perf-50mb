export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Authorisation {
  id: string;
  status: string;
  expiryDate: string;
  attempts?: number;
  productCode: string;
  reasonCode: string;
  active?: boolean;
  accountId: string;
  ratePercent: number;
  customerId?: string;
  amount: number;
  dueDate: string;
  limitAmount?: number;
  approvedBy: string;
  feeAmount: number;
  riskBand?: string;
  score: number;
  updatedAt: string;
  note?: string;
  reference: string;
  effectiveDate: string;
  priority?: number;
  externalId: string;
  createdAt: string;
  region?: string;
  branchCode: string;
  currency: string;
  term?: number;
  channel: string;
}
