export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Premium {
  id: string;
  customerId: string;
  note: string;
  branchCode?: string;
  attempts: number;
  active: boolean;
  riskBand?: string;
  reasonCode: string;
  channel: string;
  amount?: number;
  status: string;
  score: number;
  updatedAt?: string;
  limitAmount: number;
  expiryDate: string;
  term?: number;
  priority: number;
  externalId: string;
  ratePercent?: number;
  productCode: string;
  dueDate: string;
  region?: string;
  accountId: string;
  createdAt: string;
  approvedBy?: string;
  currency: string;
  effectiveDate: string;
  feeAmount?: number;
  reference: string;
}
